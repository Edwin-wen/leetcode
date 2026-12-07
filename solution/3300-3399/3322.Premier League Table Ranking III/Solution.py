# ============================================================================
# 3322. 英超积分榜排名 III - 方法一：窗口函数
#
# 【算法思路】
# 根据题意，每支球队在每个赛季的积分 points = wins * 3 + draws，净胜球 goal_difference = goals_for - goals_against。
# 在同一赛季内，按积分降序、净胜球降序、球队名称升序确定唯一排名（由于队名唯一，不存在最终并列）。
# SQL 中使用窗口函数 RANK() OVER (PARTITION BY season_id ORDER BY ...) 计算排名，Pandas 中按多键排序后通过 groupby(「season_id」).cumcount() + 1 生成赛季内排名，最后按要求排序输出。
#
# 【图示推演】
# 以单赛季两支同分球队为例：
#   TeamA: wins=20, draws=5, gf=50, ga=20 -> points=65, gd=+30
#   TeamB: wins=20, draws=5, gf=48, ga=20 -> points=65, gd=+28
#   按 (points DESC, gd DESC, team_name ASC) 排序：
#   1. TeamA (points=65, gd=+30) -> position = 1
#   2. TeamB (points=65, gd=+28) -> position = 2
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要开销在按赛季及排名规则排序。
# 空间复杂度：O(n)，用于存储中间计算列及排序结果。
# ============================================================================

import pandas as pd


def process_team_standings(season_stats: pd.DataFrame) -> pd.DataFrame:
    # 按胜 3 分、平 1 分计算每支球队总积分
    season_stats["points"] = season_stats["wins"] * 3 + season_stats["draws"]
    season_stats["goal_difference"] = (
        season_stats["goals_for"] - season_stats["goals_against"]
    )

    # 按赛季升序、积分降序、净胜球降序、队名升序排列
    season_stats = season_stats.sort_values(
        ["season_id", "points", "goal_difference", "team_name"],
        ascending=[True, False, False, True],
    )

    # 在每个赛季分组内生成从 1 开始的连续排名
    season_stats["position"] = season_stats.groupby("season_id").cumcount() + 1

    return season_stats[
        ["season_id", "team_id", "team_name", "points", "goal_difference", "position"]
    ]
