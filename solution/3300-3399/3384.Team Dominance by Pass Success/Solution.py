# ============================================================================
# 3384. 球队传球成功的优势得分 - 方法一：双表连接 + 分组求和
# 【算法思路】
# 将 Passes 表分别按 pass_from 和 pass_to 与 Teams 表进行两次等值连接，得到每次传球的发起方球队与接收方球队。
# 根据 time_stamp <= '45:00' 划分上半场 (1) 与下半场 (2)，同队传球计 +1 分、跨队截获计 -1 分，最后按发起方球队名和半场编号分组求和并升序排列。
# 【图示推演】
# Passes: (p1 -> p2, 12:00), (p1 -> p3, 50:00); Teams: p1,p2 属 TeamA, p3 属 TeamB
# 连接后: (TeamA, TeamA, 12:00) -> half=1, score=+1
#         (TeamA, TeamB, 50:00) -> half=2, score=-1
# 按 (team_name, half_number) 分组求和并排序 -> (TeamA, 1, 1), (TeamA, 2, -1)
# 【复杂度分析】
# 时间复杂度：O(P log P + T)，其中 P 为传球记录数，T 为球员数。空间复杂度：O(P + T)。
# ============================================================================

import pandas as pd


def calculate_team_dominance(teams: pd.DataFrame, passes: pd.DataFrame) -> pd.DataFrame:
    # 两次 merge 分别关联传球发起方与接收方所属球队
    passes_with_teams = passes.merge(
        teams, left_on="pass_from", right_on="player_id", suffixes=("", "_team_from")
    ).merge(
        teams,
        left_on="pass_to",
        right_on="player_id",
        suffixes=("_team_from", "_team_to"),
    )
    # 按时间戳划分上半场 (<=45:00) 与下半场 (>45:00)
    passes_with_teams["half_number"] = passes_with_teams["time_stamp"].apply(
        lambda x: 1 if x <= "45:00" else 2
    )
    # 同队传球得 +1 分，被对方截获扣 -1 分
    passes_with_teams["dominance"] = passes_with_teams.apply(
        lambda row: 1 if row["team_name_team_from"] == row["team_name_team_to"] else -1,
        axis=1,
    )
    result = (
        passes_with_teams.groupby(["team_name_team_from", "half_number"])["dominance"]
        .sum()
        .reset_index()
    )
    result.columns = ["team_name", "half_number", "dominance"]
    result = result.sort_values(by=["team_name", "half_number"])
    return result
