# ============================================================================
# 3384. 球队传球成功的优势得分 - 方法一：双表连接 + 分组求和
# 【题目描述】
# 表：Teams
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | player_id | int |
# | team_name | varchar |
# +-------------+---------+
# player_id 是这张表的唯一主键。
# 每一行包含队员的唯一标识以及在该场比赛中参赛的某支队伍的名称。
#
# 表：Passes
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | pass_from | int |
# | time_stamp | varchar |
# | pass_to | int |
# +-------------+---------+
# (pass_from, time_stamp) 是这张表的主键。
# pass_from 是指向 Teams 表 player_id 字段的外键。
# 每一行代表比赛期间的一次传球，time_stamp 表示传球发生的分钟时间（00:00-90:00），
# pass_to 表示 player_id 对应队员接球。
#
# 编写一个解决方案来计算每支球队 在上下两个半场的优势得分。规则如下：
#
# - 一场比赛分为两个半场：上半场（00:00-45:00 分钟）和 下半场（45:01-90:00 分钟）
#
# - 优势得分是根据成功和截获的传球来计算的：
#
# - 当 pass_to 是 同球队 的队员：+1 分
#
# - 当 pass_to 是 对方球队 的队员（截获）：-1 分
#
# - 更高的优势得分表明传球表现更好
#
# 返回结果表以 team_name 和 half_number 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# Teams 表：
#
# +------------+-----------+
# | player_id | team_name |
# +------------+-----------+
# | 1 | Arsenal |
# | 2 | Arsenal |
# | 3 | Arsenal |
# | 4 | Chelsea |
# | 5 | Chelsea |
# | 6 | Chelsea |
# +------------+-----------+
#
# Passes 表：
#
# +-----------+------------+---------+
# | pass_from | time_stamp | pass_to |
# +-----------+------------+---------+
# | 1 | 00:15 | 2 |
# | 2 | 00:45 | 3 |
# | 3 | 01:15 | 1 |
# | 4 | 00:30 | 1 |
# | 2 | 46:00 | 3 |
# | 3 | 46:15 | 4 |
# | 1 | 46:45 | 2 |
# | 5 | 46:30 | 6 |
# +-----------+------------+---------+
#
# 输出：
#
# +-----------+-------------+-----------+
# | team_name | half_number | dominance |
# +-----------+-------------+-----------+
# | Arsenal | 1 | 3 |
# | Arsenal | 2 | 1 |
# | Chelsea | 1 | -1 |
# | Chelsea | 2 | 1 |
# +-----------+-------------+-----------+
#
# 解释：
#
# - 前半场（00:00-45:00）：
#
# - 阿森纳的传球：
#
# - 1 → 2 (00:15)：成功传球（+1）
#
# - 2 → 3 (00:45)：成功传球（+1）
#
# - 3 → 1 (01:15)：成功传球（+1）
#
# - 切尔西的传球：
#
# - 4 → 1 (00:30): 被阿森纳截获（-1）
#
# - 下半场（45:01-90:00）：
#
# - 阿森纳的传球：
#
# - 2 → 3 (46:00)：成功传球（+1）
#
# - 3 → 4 (46:15)：被切尔西截获 (-1)
#
# - 1 → 2 (46:45)：成功传球（+1）
#
# - 切尔西的传球：
#
# - 5 → 6 (46:30)：成功传球（+1）
#
# - 结果以 team_name 和 half_number 升序排序
#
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
