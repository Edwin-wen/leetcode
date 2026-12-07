# ============================================================================
# 3586. 寻找 COVID 康复患者 - 方法一：分组统计 + 等值连接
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
