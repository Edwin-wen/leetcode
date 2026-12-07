# ============================================================================
# 3617. 查找具有螺旋学习模式的学生 - 方法一：连续性校验 + 周期匹配
#
# 【算法思路】
# 按学生分组并将全部学习记录按 (session_date, session_id) 升序排列，首先检查相邻两次学习的日期间隔是否均不超过 2 天，只要出现 > 2 天的断层即整段不合法。
# 对日期连续的学生，取不同学科数 k 作为周期长度，校验 k >= 3、总记录数 n >= 2k 且 n 能被 k 整除。
# 最后逐位比对整段学科序列是否严格等于前 k 门课的周期重复，满足则汇总总学习时长并与 students 表关联，按周期长度降序、总学习时长降序输出。
#
# 【图示推演】
# 某学生按日期排序后的学习记录：[Math, Phys, Chem, Math, Phys, Chem]
# 相邻日期差均 <= 2 天 -> 通过连续性校验
# 不同学科数 k = 3 (>=3)，总记录数 n = 6 (>=2k 且 6%3==0)
# 首轮 [Math, Phys, Chem] 重复 2 次与原序列完全一致 -> 合法螺旋模式
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为学习记录总数。
# ============================================================================

import pandas as pd


def find_study_spiral_pattern(
    students: pd.DataFrame, study_sessions: pd.DataFrame
) -> pd.DataFrame:
    study_sessions = study_sessions.copy()
    study_sessions["session_date"] = pd.to_datetime(study_sessions["session_date"])

    result = []

    for student_id, group in study_sessions.groupby("student_id"):
        # 按学习日期与场次编号排序，确定学习先后顺序
        group = group.sort_values(["session_date", "session_id"]).reset_index(drop=True)
        # One gap longer than two days breaks the whole record. A later fragment
        # is not a separate spiral.
        if len(group) >= 2:
            gaps = group["session_date"].diff().dt.days.iloc[1:]
            # 若任意相邻两次学习间隔超过 2 天，则整段不满足连续性要求
            if (gaps > 2).any():
                continue
        _check_pattern(student_id, [row for _, row in group.iterrows()], result)

    df_result = pd.DataFrame(
        result, columns=["student_id", "cycle_length", "total_study_hours"]
    )

    if df_result.empty:
        return pd.DataFrame(
            columns=[
                "student_id",
                "student_name",
                "major",
                "cycle_length",
                "total_study_hours",
            ]
        )

    df_result = df_result.merge(students, on="student_id")
    df_result = df_result[
        ["student_id", "student_name", "major", "cycle_length", "total_study_hours"]
    ]

    return df_result.sort_values(
        by=["cycle_length", "total_study_hours"], ascending=[False, False]
    ).reset_index(drop=True)


def _check_pattern(student_id, sessions, result):
    subjects = [row["subject"] for row in sessions]
    hours = sum(row["hours_studied"] for row in sessions)

    n = len(subjects)
    # Cycle length is the number of distinct subjects, not an arbitrary divisor.
    cycle_len = len(set(subjects))
    # 周期长度 k 为不同学科数，需满足 k >= 3 且总记录数至少为 2 个完整周期
    if cycle_len < 3 or n < cycle_len * 2 or n % cycle_len != 0:
        return

    first_cycle = subjects[:cycle_len]
    # 校验整段学科序列是否严格由首轮 k 门课周期性重复构成
    if subjects != first_cycle * (n // cycle_len):
        return

    result.append(
        {
            "student_id": student_id,
            "cycle_length": cycle_len,
            "total_study_hours": hours,
        }
    )
