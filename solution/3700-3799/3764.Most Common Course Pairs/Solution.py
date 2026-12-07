# ============================================================================
# 3764. 最常见的课程组合 - 方法一：分组统计 + 窗口位移
#
# 【算法思路】
# 首先按 user_id 分组，筛选出完成课程数 >= 5 且平均评分 >= 4 的顶尖学生（top_students）。
# 接着仅保留这些顶尖学生的完课记录，按 user_id 分区、completion_date 升序排列，利用窗口函数 LEAD（或 pandas 的 shift(-1)）取出每门课紧接着完成的下一门课，构成连续课程对 (first_course, second_course)。
# 过滤掉每个学生最后一门课对应的空值后，按 (first_course, second_course) 分组计数，并按频次降序、两门课程名称升序排列输出。
#
# 【图示推演】
# 假设顶尖学生 u1 按日期完成的课程为: A -> B -> C：
# 窗口 LEAD / shift(-1) 生成相邻对：
#   (A, B), (B, C), (C, NULL)
# 过滤掉 second_course 为 NULL 的记录，保留 (A, B) 与 (B, C)。
# 汇总所有顶尖学生的课程对，按 (first_course, second_course) 统计出现次数并排序。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，主要开销在于按用户和完成日期排序及最终结果排序。
# 空间复杂度：O(n)，用于存储筛选后的中间表与课程对计数结果。
# ============================================================================

import pandas as pd


def topLearnerCourseTransitions(course_completions: pd.DataFrame) -> pd.DataFrame:
    grp = course_completions.groupby("user_id")
    # 按用户分组筛选完成课程数 >= 5 且平均分 >= 4 的顶尖学生
    top_students = grp.filter(
        lambda df: df.shape[0] >= 5 and df["course_rating"].mean() >= 4
    )["user_id"].unique()

    df = course_completions[course_completions["user_id"].isin(top_students)].copy()
    df = df.sort_values(["user_id", "completion_date"])
    # 按完成时间排序后通过 shift(-1) 获取同一用户的下一门课程
    df["second_course"] = df.groupby("user_id")["course_name"].shift(-1)
    df["first_course"] = df["course_name"]

    pairs = df[df["second_course"].notna()][["first_course", "second_course"]]

    result = (
        # 过滤末尾空值后按课程对分组计数，并按频次降序、课程名升序排列
        pairs.groupby(["first_course", "second_course"])
        .size()
        .reset_index(name="transition_count")
        .sort_values(
            ["transition_count", "first_course", "second_course"],
            ascending=[False, True, True],
            key=lambda col: col.str.lower() if col.dtype == "object" else col,
        )
        .reset_index(drop=True)
    )

    return result
