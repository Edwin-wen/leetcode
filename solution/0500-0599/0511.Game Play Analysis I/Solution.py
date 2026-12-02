# ============================================================================
# 511. 游戏玩法分析 I - 方法一：按玩家分组求最早日期
#
# 【算法思路】
# 每位玩家在 Activity 表中对应多条登录记录，首次登录日期即该玩家所有记录中 event_date 的最小值。
# 因此只需按 player_id 分组聚合，并对 event_date 求最小值 MIN(event_date) 即可。
#
# 【图示推演】
# Activity 按 player_id 分组：
# player_id = 1: [2016-03-01, 2016-05-02] -> min = 2016-03-01
# player_id = 2: [2017-06-25] -> min = 2017-06-25
# player_id = 3: [2016-03-02, 2018-07-03] -> min = 2016-03-02
#
# 【复杂度分析】
# 时间复杂度 O(n log n) 或 O(n)（取决于分组哈希/排序实现），空间复杂度 O(n)。
#
# 【语言实现说明】
# Pandas 实现使用 groupby("player_id").agg(first_login=("event_date", "min")) 聚合并重置索引。
# ============================================================================

import pandas as pd


def game_analysis(activity: pd.DataFrame) -> pd.DataFrame:
    return (
        # 按 player_id 分组聚合
        activity.groupby("player_id")
        # 取每组 event_date 的最小值并命名为 first_login，随后重置索引
        .agg(first_login=("event_date", "min"))
        .reset_index()
    )
