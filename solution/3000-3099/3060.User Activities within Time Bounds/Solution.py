# ============================================================================
# 3060. 时间范围内的用户活动 - 方法一：窗口函数 + 时间函数
#
# 【题目描述】
# 表：Sessions
#
# +---------------+----------+
# | Column Name | Type |
# +---------------+----------+
# | user_id | int |
# | session_start | datetime |
# | session_end | datetime |
# | session_id | int |
# | session_type | enum |
# +---------------+----------+
# session_id 是这张表中有不同值的列。
# session_type 是 (Viewer, Streamer) 的一个 ENUM (category) 类型。
# 这张表包含 user id, session start, session end, session id 和 session 类型。
#
# 编写一个解决方案，以查找 至少有一个相同 类型的 连续会话（无论是“Viewer”还是“Streamer”）的 用户，且会话 之间 的 最大 间隔为 12 小时。
#
# 返回结果表，以 user_id 升序 排序。
#
# 结果格式如下所述。
#
# 示例：
#
# 输入:
# Sessions 表:
# +---------+---------------------+---------------------+------------+--------------+
# | user_id | session_start | session_end | session_id | session_type |
# +---------+---------------------+---------------------+------------+--------------+
# | 101 | 2023-11-01 08:00:00 | 2023-11-01 09:00:00 | 1 | Viewer |
# | 101 | 2023-11-01 10:00:00 | 2023-11-01 11:00:00 | 2 | Streamer |
# | 102 | 2023-11-01 13:00:00 | 2023-11-01 14:00:00 | 3 | Viewer |
# | 102 | 2023-11-01 15:00:00 | 2023-11-01 16:00:00 | 4 | Viewer |
# | 101 | 2023-11-02 09:00:00 | 2023-11-02 10:00:00 | 5 | Viewer |
# | 102 | 2023-11-02 12:00:00 | 2023-11-02 13:00:00 | 6 | Streamer |
# | 101 | 2023-11-02 13:00:00 | 2023-11-02 14:00:00 | 7 | Streamer |
# | 102 | 2023-11-02 16:00:00 | 2023-11-02 17:00:00 | 8 | Viewer |
# | 103 | 2023-11-01 08:00:00 | 2023-11-01 09:00:00 | 9 | Viewer |
# | 103 | 2023-11-02 20:00:00 | 2023-11-02 23:00:00 | 10 | Viewer |
# | 103 | 2023-11-03 09:00:00 | 2023-11-03 10:00:00 | 11 | Viewer |
# +---------+---------------------+---------------------+------------+--------------+
# 输出:
# +---------+
# | user_id |
# +---------+
# | 102 |
# | 103 |
# +---------+
# 解释:
# - 用户 ID 101 将不会包含在最终输出中，因为他们没有相同会话类型的连续回话。
# - 用户 ID 102 将会包含在最终输出中，因为他们分别有两个 session ID 为 3 和 4 的 viewer 会话，并且时间间隔在 12 小时内。
# - 用户 ID 103 参与了两次 viewer 会话，间隔不到 12 小时，会话 ID 为 10 和 11。因此，用户 103 将会被包含在最终输出中。
# 输出表根据 user_id 升序排列。
#
# 【算法思路】
# 要求同一用户在相同 session_type 下，存在两次连续会话的间隔不超过 12 小时。
# 按 (user_id, session_type) 分组并按会话时间排序，使用窗口函数 LAG（或 Pandas shift(1)）
# 获取同一用户同类型的上一次会话结束时间 prev_session_end。
# 筛选满足 session_start <= prev_session_end + 12 小时的记录，对 user_id 去重并升序返回。
#
# 【图示推演】
# 某用户 Viewer 会话按时间排序：
#   会话 1: 10:00 ~ 11:00 -> prev_session_end = NULL
#   会话 2: 20:00 ~ 21:00 -> 20:00 - 11:00 = 9h <= 12h -> 命中！保留该 user_id
# 最后对命中的 user_id 去重输出。
#
# 【复杂度分析】
# 时间复杂度：O(n log n)，其中 n 为会话记录数，分区排序耗时 O(n log n)。
# 空间复杂度：O(n)，窗口计算与去重所需的临时空间。
# ============================================================================

import pandas as pd


def user_activities(sessions: pd.DataFrame) -> pd.DataFrame:
    sessions = sessions.sort_values(by=["user_id", "session_start"])
    # 按用户与会话类型分组，通过 shift(1) 获取上一次同类型会话的结束时间
    sessions["prev_session_end"] = sessions.groupby(["user_id", "session_type"])[
        "session_end"
    ].shift(1)
    # 筛选相邻同类型会话间隔不超过 12 小时的记录并去重用户 ID
    sessions_filtered = sessions[
        sessions["session_start"] - sessions["prev_session_end"]
        <= pd.Timedelta(hours=12)
    ]
    return pd.DataFrame({"user_id": sessions_filtered["user_id"].unique()})
