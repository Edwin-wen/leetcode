# ============================================================================
# 550. 游戏玩法分析 IV - 方法一：分组求首登日 + 左连接次日匹配
#
# 【算法思路】
# 次日留存率定义为「首次登录后的第二天再次登录的玩家数 / 总玩家数」，需先确定每位玩家的首次登录日期 MIN(event_date)。
# SQL 实现先通过子查询按 player_id 分组求出首登日期表 a，再左连接原表 Activity b（匹配条件为同玩家且 DATEDIFF(a.event_date, b.event_date) = -1，即 b 比 a 晚 1 天）。
# 由于每个玩家在首登表 a 中仅占一行且 (player_id, event_date) 为主键，右表 b 最多匹配一行；直接对 b.event_date IS NOT NULL 求平均值并保留两位小数即可。
#
# 【图示推演】
# 示例：玩家 1 首登 2016-03-01（且有 03-02 记录），玩家 2 首登 2017-06-25（无次日），玩家 3 首登 2016-03-02（无次日）
# 左连接结果：玩家 1 -> b.event_date=2016-03-02 (1)；玩家 2 -> NULL (0)；玩家 3 -> NULL (0)
# 平均值 ROUND(AVG(1, 0, 0), 2) = 0.33
#
# 【复杂度分析】
# - 时间复杂度：O(n log n)，主要耗时在按 player_id 分组聚合及连接操作，n 为活动记录行数。
# - 空间复杂度：O(u)，u 为去重玩家数，用于存储每位玩家的首登日期。
#
# 【语言实现说明】
# Pandas DataFrame 实现：使用 groupby + transform(min) 计算每位玩家的首次登录日期，再筛选出与首登日相差 1 天的记录数除以总去重玩家数。
# ============================================================================

import pandas as pd


def gameplay_analysis(activity: pd.DataFrame) -> pd.DataFrame:
    # 按 player_id 分组计算每位玩家的首次登录日期并广播回原表
    activity["first"] = activity.groupby("player_id").event_date.transform(min)
    # 筛选出登录日期恰好等于首次登录日期加 1 天的次日留存记录
    activity_2nd_day = activity[
        activity["first"] + pd.DateOffset(1) == activity["event_date"]
    ]

    # 用次日留存玩家数除以总去重玩家数，四舍五入保留两位小数
    return pd.DataFrame(
        {"fraction": [round(len(activity_2nd_day) / activity.player_id.nunique(), 2)]}
    )
