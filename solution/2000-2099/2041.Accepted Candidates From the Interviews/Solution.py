# ============================================================================
# 2041. 面试中被录取的候选人 - 方法一：连接表 + 分组 + 过滤
# 【算法思路】
# 候选人信息与各轮面试成绩分别存储在 Candidates 和 Rounds 表中，通过 interview_id 关联。
# 先内连接两表并过滤工作年限 years_of_exp >= 2 的记录，再按 candidate_id 分组累加各轮分数，最后筛出总分严格大于 15 的候选人。
# 【图示推演】
# Candidates(id=11, exp=3, interview=104) JOIN Rounds(interview=104, scores=[8, 9])
#   -> 过滤 exp >= 2 保留 id=11
#   -> 按 candidate_id 分组求和：SUM(score) = 8 + 9 = 17
#   -> HAVING SUM(score) > 15 成立，输出 candidate_id = 11
# 【复杂度分析】
# 时间复杂度：O(m + n)，其中 m、n 分别为两表的行数（基于哈希连接与哈希分组）。
# 空间复杂度：O(m + n)。
# ============================================================================

import pandas as pd


def accepted_candidates(candidates: pd.DataFrame, rounds: pd.DataFrame) -> pd.DataFrame:
    # 按 interview_id 内连接候选人表与面试轮次表
    merged_df = pd.merge(candidates, rounds, on="interview_id")
    # 筛选工作年限至少为 2 年的候选人记录
    filtered_df = merged_df[merged_df["years_of_exp"] >= 2]
    # 按 candidate_id 分组并累加各轮面试得分
    grouped_df = filtered_df.groupby("candidate_id").agg({"score": "sum"})
    # 过滤总分严格大于 15 的候选人并提取 candidate_id 列
    return grouped_df[grouped_df["score"] > 15].reset_index()[["candidate_id"]]
