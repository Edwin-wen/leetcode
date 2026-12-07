# ============================================================================
# 3832. 查找具有持续行为模式的用户 - 方法一：筛选 + 分组 + 聚合
#
# 【算法思路】
# 首先按 (user_id, action_date) 统计每天的操作数，仅保留 cnt = 1 的记录，以满足「每天只执行一个操作」的要求。
# 接着按 (user_id, action) 分区并按 action_date 升序编号 rn，利用「日期减去行号天数（action_date - rn）」的经典连续区间分组技巧，使同一用户同一操作的连续日期映射到相同的分组键 grp。
# 最后按 (user_id, action, grp) 聚合出每段连续天数 streak_length 及起止日期，过滤 streak_length >= 5，对每个用户保留最长的一段，并按 streak_length 降序、user_id 升序输出。
#
# 【图示推演】
# 以用户 1 连续 5 天 login 为例：
#   日期: 01-01(rn=1), 01-02(rn=2), 01-03(rn=3), 01-04(rn=4), 01-05(rn=5)
#   grp = action_date - rn 天 -> 全部等于 2023-12-31（归为同一连续段）
#   聚合得 streak_length = 5 >= 5, start=01-01, end=01-05。
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，主要开销来自窗口函数/分组排序操作，n 为表行数。
# - 空间复杂度：O(n)，用于存储中间分组与聚合结果。
# ============================================================================

import pandas as pd


def find_behaviorally_stable_users(activity: pd.DataFrame) -> pd.DataFrame:
    activity['action_date'] = pd.to_datetime(activity['action_date'])

    # Filter users with only a single action per day
    df = activity.assign(
        cnt=activity.groupby(['user_id', 'action_date'])['action'].transform('count')
    )
    # 仅保留每天恰好执行一次操作的记录，并按用户、行为与日期排序
    df = df[df['cnt'] == 1].sort_values(['user_id', 'action', 'action_date'])

    # Identify consecutive intervals
    df['rn'] = df.groupby(['user_id', 'action'])['action_date'].rank(method='first')
    # 用日期减去组内序号天数，将连续日期映射到同一分组键 grp
    df['grp'] = df['action_date'] - pd.to_timedelta(df['rn'], unit='D')

    # Aggregate streaks
    streaks = (
        df.groupby(['user_id', 'action', 'grp'])
        .agg(
            streak_length=('action_date', 'count'),
            start_date=('action_date', 'min'),
            end_date=('action_date', 'max'),
        )
        .reset_index()
    )

    # Filter and get the longest streak for each user
    res = streaks[streaks['streak_length'] >= 5].sort_values(
        ['streak_length', 'user_id'], ascending=[False, True]
    )

    # 每个用户仅保留最长的符合条件连续行为序列
    return res.groupby('user_id').head(1)[
        ['user_id', 'action', 'streak_length', 'start_date', 'end_date']
    ]
