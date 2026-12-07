# ============================================================================
# 3611. 查找超预订员工 - 方法一：分组聚合 + 连接查询
#
# 【算法思路】
# 从会议日期提取年份与周一至周日的周序号，按 (employee_id, year, week) 分组对会议时长求和，得到每位员工每周的会议总时长。
# 筛选出每周会议总时长 >= 20 小时的记录（即会议密集周），再按员工分组统计密集周数 meeting_heavy_weeks。
# 关联 employees 表并保留 meeting_heavy_weeks >= 2 的员工，最后按密集周数降序、员工姓名升序输出。
#
# 【图示推演】
# 员工 1：第 1 周共 22 小时（密集），第 2 周共 15 小时，第 3 周共 25 小时（密集）
# 按周聚合后筛选 hours >= 20 -> 得到第 1 周、第 3 周
# 按员工计数：meeting_heavy_weeks = 2 >= 2 -> 保留并关联员工信息输出
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为会议记录数。
# ============================================================================

import pandas as pd


def find_overbooked_employees(
    employees: pd.DataFrame, meetings: pd.DataFrame
) -> pd.DataFrame:
    meetings["meeting_date"] = pd.to_datetime(meetings["meeting_date"])
    # 提取 ISO 年份与周数，避免跨年同周号错误合并
    meetings["year"] = meetings["meeting_date"].dt.isocalendar().year
    meetings["week"] = meetings["meeting_date"].dt.isocalendar().week

    week_meeting_hours = (
        # 按员工、年份、周数分组汇总每周会议总时长
        meetings.groupby(["employee_id", "year", "week"], as_index=False)[
            "duration_hours"
        ]
        .sum()
        .rename(columns={"duration_hours": "hours"})
    )

    # 筛选每周会议总时长不少于 20 小时的会议密集周
    intensive_weeks = week_meeting_hours[week_meeting_hours["hours"] >= 20]

    intensive_count = (
        intensive_weeks.groupby("employee_id")
        .size()
        .reset_index(name="meeting_heavy_weeks")
    )

    result = intensive_count.merge(employees, on="employee_id")

    # 仅保留会议密集周数不少于 2 周的员工
    result = result[result["meeting_heavy_weeks"] >= 2]

    result = result.sort_values(
        ["meeting_heavy_weeks", "employee_name"], ascending=[False, True]
    )

    return result[
        ["employee_id", "employee_name", "department", "meeting_heavy_weeks"]
    ].reset_index(drop=True)
