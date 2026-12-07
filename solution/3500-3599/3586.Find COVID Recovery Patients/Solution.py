# ============================================================================
# 3586. 寻找 COVID 康复患者 - 方法一：分组统计 + 等值连接
#
# 【题目描述】
# 表：patients
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | patient_id | int |
# | patient_name| varchar |
# | age | int |
# +-------------+---------+
# patient_id 是这张表的唯一主键。
# 每一行表示一个患者的信息。
#
# 表：covid_tests
#
# +-------------+---------+
# | Column Name | Type |
# +-------------+---------+
# | test_id | int |
# | patient_id | int |
# | test_date | date |
# | result | varchar |
# +-------------+---------+
# test_id 是这张表的唯一主键。
# 每一行代表一个 COVID 检测结果。结果可以是阳性、阴性或不确定。
#
# 编写一个解决方案以找到从 COVID 中康复的患者——那些曾经检测呈阳性但后来检测呈阴性的患者。
#
# - 患者如果 至少有一次阳性 检测结果后，在 之后的日期 至少有一次 阴性 检测结果，则被认为已康复。
#
# - 计算从 首次阳性检测 结果到 该阳性检测 后的 首次阴性检测结果 之间的 康复时间（以天为单位）
#
# - 仅包括 同时具有阳性及阴性检测结果的患者
#
# 返回结果表以 recovery_time 升序 排序，然后以 patient_name 升序 排序。
#
# 结果格式如下所示。
#
# 示例：
#
# 输入：
#
# patients 表：
#
# +------------+--------------+-----+
# | patient_id | patient_name | age |
# +------------+--------------+-----+
# | 1 | Alice Smith | 28 |
# | 2 | Bob Johnson | 35 |
# | 3 | Carol Davis | 42 |
# | 4 | David Wilson | 31 |
# | 5 | Emma Brown | 29 |
# +------------+--------------+-----+
#
# covid_tests 表：
#
# +---------+------------+------------+--------------+
# | test_id | patient_id | test_date | result |
# +---------+------------+------------+--------------+
# | 1 | 1 | 2023-01-15 | Positive |
# | 2 | 1 | 2023-01-25 | Negative |
# | 3 | 2 | 2023-02-01 | Positive |
# | 4 | 2 | 2023-02-05 | Inconclusive |
# | 5 | 2 | 2023-02-12 | Negative |
# | 6 | 3 | 2023-01-20 | Negative |
# | 7 | 3 | 2023-02-10 | Positive |
# | 8 | 3 | 2023-02-20 | Negative |
# | 9 | 4 | 2023-01-10 | Positive |
# | 10 | 4 | 2023-01-18 | Positive |
# | 11 | 5 | 2023-02-15 | Negative |
# | 12 | 5 | 2023-02-20 | Negative |
# +---------+------------+------------+--------------+
#
# 输出：
#
# +------------+--------------+-----+---------------+
# | patient_id | patient_name | age | recovery_time |
# +------------+--------------+-----+---------------+
# | 1 | Alice Smith | 28 | 10 |
# | 3 | Carol Davis | 42 | 10 |
# | 2 | Bob Johnson | 35 | 11 |
# +------------+--------------+-----+---------------+
#
# 解释：
#
# - Alice Smith (patient_id = 1):
#
# - 首次阳性检测：2023-01-15
#
# - 阳性检测后的首次阴性检测：2023-01-25
#
# - 康复时间：25 - 15 = 10 天
#
# - Bob Johnson (patient_id = 2):
#
# - 首次阳性检测：2023-02-01
#
# - 测试结果不明确：2023-02-05（忽略计算康复时间）
#
# - 阳性检测后的首次阴性检测：2023-02-12
#
# - 康复时间：12 - 1 = 11 天
#
# - Carol Davis (patient_id = 3):
#
# - 检测呈阴性：2023-01-20（在阳性检测前）
#
# - 首次阳性检测：2023-02-10
#
# - 阳性检测后的首次阴性检测：2023-02-20
#
# - 康复时间：20 - 10 = 10 天
#
# - 没有包含的患者：
#
# - David Wilson（patient_id = 4）：只有阳性检测，之后没有阴性检测。
#
# - Emma Brown（patient_id = 5）：只有阴性检测，从未有阳性检测。
#
# 输出表以 recovery_time 升序排序，然后以 patient_name 升序排序。
#
# 【算法思路】
# 先从检测记录中筛选阳性记录，按患者分组取最小检测日期，得到每位患者的首次阳性日期 first_positive_date。
# 再将检测记录与首次阳性表按患者连接，筛选检测日期严格晚于首次阳性日期的阴性记录，按患者分组取最小日期得到首次康复阴性日期。
# 最后内连接两张汇总表与患者信息表，计算日期差作为康复天数，并按康复天数升序、患者姓名升序输出。
#
# 【图示推演】
# 患者 1 检测记录：(01-01 阴), (01-05 阳), (01-10 阳), (01-15 阴), (01-20 阴)
# Step 1 首次阳性：first_positive_date = 01-05
# Step 2 晚于 01-05 的首次阴性：first_negative_date = 01-15
# Step 3 康复时间：DATEDIFF(01-15, 01-05) = 10 天
#
# 【复杂度分析】
# 时间复杂度 O(n log n)，空间复杂度 O(n)，其中 n 为检测记录总数。
# ============================================================================

import pandas as pd


def find_covid_recovery_patients(
    patients: pd.DataFrame, covid_tests: pd.DataFrame
) -> pd.DataFrame:
    covid_tests["test_date"] = pd.to_datetime(covid_tests["test_date"])

    pos = (
        # 筛选阳性记录并按患者分组，求得首次阳性日期
        covid_tests[covid_tests["result"] == "Positive"]
        .groupby("patient_id", as_index=False)["test_date"]
        .min()
    )
    pos.rename(columns={"test_date": "first_positive_date"}, inplace=True)

    neg = covid_tests.merge(pos, on="patient_id")
    neg = neg[
        # 筛选晚于首次阳性日期的阴性检测记录
        (neg["result"] == "Negative") & (neg["test_date"] > neg["first_positive_date"])
    ]
    # 按患者分组取最小日期，得到首次阳性后的首次阴性日期
    neg = neg.groupby("patient_id", as_index=False)["test_date"].min()
    neg.rename(columns={"test_date": "first_negative_date"}, inplace=True)

    df = pos.merge(neg, on="patient_id")
    # 计算首次阴性与首次阳性之间的天数差作为康复时间
    df["recovery_time"] = (
        df["first_negative_date"] - df["first_positive_date"]
    ).dt.days

    out = df.merge(patients, on="patient_id")[
        ["patient_id", "patient_name", "age", "recovery_time"]
    ]
    # 按康复时间升序、患者姓名升序排序返回
    return out.sort_values(by=["recovery_time", "patient_name"]).reset_index(drop=True)
