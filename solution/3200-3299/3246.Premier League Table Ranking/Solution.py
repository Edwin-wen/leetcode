# ============================================================================
# 3246. 英超积分榜排名 - 方法一：窗口函数
# 【算法思路】
# 根据胜场得 3 分、平局得 1 分的规则计算每支球队的总积分 points = wins * 3 + draws。
# 使用 RANK() 窗口函数（Pandas 中对应 rank(method='min', ascending=False)）按积分降序计算排名，使同分球队获得相同名次，最后按积分降序、队名升序输出。
# 【图示推演】
# TeamStats(wins, draws) -> 计算 points = wins * 3 + draws
# RANK() OVER (ORDER BY points DESC) -> 同分并列，后续名次跳过
# ORDER BY points DESC, team_name ASC -> 生成最终英超积分榜
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为球队数量。
# ============================================================================

import pandas as pd


def calculate_team_standings(team_stats: pd.DataFrame) -> pd.DataFrame:
    # 按胜 3 分、平 1 分计算每支球队总积分
    team_stats["points"] = team_stats["wins"] * 3 + team_stats["draws"]
    # 使用最小名次法按积分降序排名，同分并列
    team_stats["position"] = team_stats["points"].rank(method="min", ascending=False)
    team_stats = team_stats.sort_values(
        by=["points", "team_name"], ascending=[False, True]
    )
    return team_stats[["team_id", "team_name", "points", "position"]]
