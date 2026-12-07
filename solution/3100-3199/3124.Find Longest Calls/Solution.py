# ============================================================================
# 3124. 查找最长的电话 - 方法一：等值连接 + 窗口函数 RANK
# 【算法思路】
# 将 Calls 表与 Contacts 表按 contact_id = id 等值连接，获取联系人姓名与通话信息。
# 将秒数 duration 格式化为 HH:MM:SS 字符串，并按通话类型 type 分组、按 duration 降序使用 RANK() 计算组内排名 rk。
# 筛选出 rk <= 3 的记录，最后按 type、duration_formatted、first_name 均降序排序返回。
# 【图示推演】
# 1. Calls JOIN Contacts -> 每条通话附带 first_name
# 2. 按 type (incoming / outgoing) 分区，对 duration 降序计算 RANK() -> 记为 rk
# 3. 过滤 WHERE rk <= 3，保留呼入与呼出各自时长前三名
# 4. 按 type DESC, duration_formatted DESC, first_name DESC 输出。
# 【复杂度分析】
# 时间复杂度：O(N log N)，其中 N 为 Calls 表行数，主要消耗在分组排序上。
# 空间复杂度：O(N)，用于连接后的中间结果与排名列。
# ============================================================================

import pandas as pd


def find_longest_calls(contacts: pd.DataFrame, calls: pd.DataFrame) -> pd.DataFrame:
    # 将通话表与联系人表按联系人编号等值连接
    merged_data = calls.merge(contacts, left_on="contact_id", right_on="id")
    # 将通话秒数转换为 HH:MM:SS 格式字符串
    merged_data["duration_formatted"] = (
        merged_data["duration"] // 3600 * 10000
        + merged_data["duration"] % 3600 // 60 * 100
        + merged_data["duration"] % 60
    ).apply(lambda x: "{:02}:{:02}:{:02}".format(x // 10000, x // 100 % 100, x % 100))

    # 按通话类型分组，对通话时长降序计算并列排名（对应 SQL RANK）
    merged_data["rk"] = merged_data.groupby("type")["duration"].rank(
        method="min", ascending=False
    )

    result = merged_data[merged_data["rk"] <= 3][
        ["first_name", "type", "duration_formatted"]
    ]
    # 筛选各类型前 3 名并按类型、格式化时长和姓名降序排列
    result = result.sort_values(
        by=["type", "duration_formatted", "first_name"], ascending=[False, False, False]
    )
    return result
