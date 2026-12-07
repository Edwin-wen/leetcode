# ============================================================================
# 3764. 最常见的课程组合 - 方法一：分组统计 + 窗口位移
#
# 【题目描述】
# 表：course_completions
#
# +-------------------+---------+
# | Column Name | Type |
# +-------------------+---------+
# | user_id | int |
# | course_id | int |
# | course_name | varchar |
# | completion_date | date |
# | course_rating | int |
# +-------------------+---------+
# (user_id, course_id) 是此表中具有不同值的列的组合。
# 每一行代表一个用户完成的课程及其评分（1-5 分）。
#
# 编写一个解决方案，通过分析顶尖学生完成课程的序列来识别 课程路径：
#
# - 只考虑 顶尖学生（完成 至少 5 门课程且平均评分 4 分或以上 的人）。
#
# - 对每个顶尖学生，确定他们按时间顺序完成的 课程序列。
#
# - 找出这些学生所学的所有 连续课程对 （课程 A → 课程 B）。
#
# - 返回课程对的频率，确定顶尖学生中最常见的课程路径。
#
# 返回结果表，按课程对频率 降序 排列，若频率相同则按第一课程名称和第二课程名称 升序 排列。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# course_completions 表：
#
# +---------+-----------+------------------+-----------------+---------------+
# | user_id | course_id | course_name | completion_date | course_rating |
# +---------+-----------+------------------+-----------------+---------------+
# | 1 | 101 | Python Basics | 2024-01-05 | 5 |
# | 1 | 102 | SQL Fundamentals | 2024-02-10 | 4 |
# | 1 | 103 | JavaScript | 2024-03-15 | 5 |
# | 1 | 104 | React Basics | 2024-04-20 | 4 |
# | 1 | 105 | Node.js | 2024-05-25 | 5 |
# | 1 | 106 | Docker | 2024-06-30 | 4 |
# | 2 | 101 | Python Basics | 2024-01-08 | 4 |
# | 2 | 104 | React Basics | 2024-02-14 | 5 |
# | 2 | 105 | Node.js | 2024-03-20 | 4 |
# | 2 | 106 | Docker | 2024-04-25 | 5 |
# | 2 | 107 | AWS Fundamentals | 2024-05-30 | 4 |
# | 3 | 101 | Python Basics | 2024-01-10 | 3 |
# | 3 | 102 | SQL Fundamentals | 2024-02-12 | 3 |
# | 3 | 103 | JavaScript | 2024-03-18 | 3 |
# | 3 | 104 | React Basics | 2024-04-22 | 2 |
# | 3 | 105 | Node.js | 2024-05-28 | 3 |
# | 4 | 101 | Python Basics | 2024-01-12 | 5 |
# | 4 | 108 | Data Science | 2024-02-16 | 5 |
# | 4 | 109 | Machine Learning | 2024-03-22 | 5 |
# +---------+-----------+------------------+-----------------+---------------+
#
# 输出：
#
# +------------------+------------------+------------------+
# | first_course | second_course | transition_count |
# +------------------+------------------+------------------+
# | Node.js | Docker | 2 |
# | React Basics | Node.js | 2 |
# | Docker | AWS Fundamentals | 1 |
# | JavaScript | React Basics | 1 |
# | Python Basics | React Basics | 1 |
# | Python Basics | SQL Fundamentals | 1 |
# | SQL Fundamentals | JavaScript | 1 |
# +------------------+------------------+------------------+
#
# 解释：
#
# - 用户 1：完成了 6 门课程，平均分为 4.5（满足顶尖学生）
#
# - 用户 2：完成了 5 门课程，平均分为 4.4（满足顶尖学生）
#
# - 用户 3：完成了 5 门课程但平均得分为 2.8（不满足资格）
#
# - 用户 4：只完成了 3 门课程（不满足资格）
#
# - 顶尖学生的课程对：
#
# - 用户 1：Python Basics → SQL Fundamentals → JavaScript → React Basics → Node.js → Docker
#
# - 用户 2：Python Basics → React Basics → Node.js → Docker → AWS Fundamentals
#
# - 最常见的路径：Node.js → Docker (2 次)，React Basics → Node.js (2 次)
#
# 结果按 transition_count 降序排列，然后按 first_course 升序排列，再按 second_course 升序排列。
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
