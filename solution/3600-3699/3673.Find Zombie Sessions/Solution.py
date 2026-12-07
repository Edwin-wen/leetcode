# ============================================================================
# 3673. 查找僵尸会话 - 方法一：分组统计
#
# 【算法思路】
# 1. 按 (session_id, user_id) 对事件表分组，统计每个会话的持续时长（最大与最小时间戳之差的分钟数）以及 scroll、click、purchase 三类事件的发生次数。
# 2. 依据僵尸会话的四个条件进行过滤：持续时长 >= 30 分钟、滚动次数 >= 5、点击滚动比 < 0.20、购买次数 == 0。
# 3. 最后按 scroll_count 降序、session_id 升序排列并返回目标列。
#
# 【图示推演】
# 事件表按 session_id 分组聚合：
#   S1 (U1): 时长=40min, scroll=6, click=1 (1/6=0.17<0.2), purchase=0 -> 满足条件(保留)
#   S2 (U2): 时长=35min, scroll=5, click=2 (2/5=0.40>=0.2), purchase=0 -> 点击比过高(过滤)
#   S3 (U3): 时长=45min, scroll=8, click=0 (0/8=0.00<0.2), purchase=1 -> 存在购买(过滤)
# 排序输出: 按 scroll_count DESC, session_id ASC -> [S1]
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，分组聚合耗时 O(n)，结果排序耗时 O(k log k)（k 为满足条件的会话数）。
# 空间复杂度：O(n)，用于存储分组聚合后的中间结果。
# ============================================================================

import pandas as pd


def find_zombie_sessions(app_events: pd.DataFrame) -> pd.DataFrame:
    # 确保时间戳列为 datetime 类型，便于计算时间差
    if not pd.api.types.is_datetime64_any_dtype(app_events["event_timestamp"]):
        app_events["event_timestamp"] = pd.to_datetime(app_events["event_timestamp"])

    # 按会话 ID 和用户 ID 分组统计行为指标
    grouped = app_events.groupby(["session_id", "user_id"])

    # 聚合计算会话时长（分钟）以及滚动、点击、购买次数
    result = grouped.agg(
        session_duration_minutes=(
            "event_timestamp",
            lambda x: (x.max() - x.min()).total_seconds() // 60,
        ),
        scroll_count=("event_type", lambda x: (x == "scroll").sum()),
        click_count=("event_type", lambda x: (x == "click").sum()),
        purchase_count=("event_type", lambda x: (x == "purchase").sum()),
    ).reset_index()

    # 筛选满足时长、点击滚动比、无购买及滚动次数条件的僵尸会话
    result = result[
        (result["session_duration_minutes"] >= 30)
        & (result["click_count"] / result["scroll_count"] < 0.2)
        & (result["purchase_count"] == 0)
        & (result["scroll_count"] >= 5)
    ]

    # 按滚动次数降序、会话 ID 升序排列
    result = result.sort_values(
        by=["scroll_count", "session_id"], ascending=[False, True]
    ).reset_index(drop=True)

    return result[["session_id", "user_id", "session_duration_minutes", "scroll_count"]]
