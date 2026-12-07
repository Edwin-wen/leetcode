# ============================================================================
# 3058. 没有共同朋友的朋友 - 方法一：子查询
#
# 【算法思路】
# 好友关系是无向的，而 Friends 表仅单向存储每对好友，因此先通过 UNION ALL 构造双向好友表 T。
# 若 u 与 v 存在共同好友 w，则在双向表 T 中必有 (u, w) 和 (v, w) 两条记录。
# 将 T 按 user_id2（共同好友 w）自连接，即可得到所有「至少有一个共同好友」的用户对集合。
# 最后在原表 Friends 中过滤掉落入该集合的用户对，按 user_id1、user_id2 升序返回。
#
# 【图示推演】
# 设原表有 (1, 2), (1, 5), (2, 5), (6, 7)：
#   构造双向表 T 含 (1,5) 与 (2,5) -> 自连接 t1.user_id2 = t2.user_id2 产生 (1, 2)
#   原表 (1, 2) 在共同好友对集合中 -> 排除
#   原表 (6, 7) 不在集合中 -> 保留
# 最终返回 (6, 7)。
#
# 【复杂度分析】
# 时间复杂度：O(E * d)，其中 E 为好友边数，d 为平均好友度，自连接枚举所有长度为 2 的路径。
# 空间复杂度：O(E * d)，存储双向关系表及自连接产生的共同好友对。
# ============================================================================

import pandas as pd


def friends_with_no_mutual_friends(friends: pd.DataFrame) -> pd.DataFrame:
    cp = friends.copy()
    t = cp[["user_id1", "user_id2"]].copy()
    # 拼接反向好友关系，构造无向双向好友表 t
    t = pd.concat(
        [
            t,
            cp[["user_id2", "user_id1"]].rename(
                columns={"user_id2": "user_id1", "user_id1": "user_id2"}
            ),
        ]
    )
    # 按共同好友 user_id2 自连接，找出所有存在共同好友的用户对
    merged = t.merge(t, left_on="user_id2", right_on="user_id2")
    # 从原表中剔除存在共同好友的对并按升序返回
    ans = cp[
        ~cp.apply(
            lambda x: (x["user_id1"], x["user_id2"])
            in zip(merged["user_id1_x"], merged["user_id1_y"]),
            axis=1,
        )
    ]
    return ans.sort_values(by=["user_id1", "user_id2"])
