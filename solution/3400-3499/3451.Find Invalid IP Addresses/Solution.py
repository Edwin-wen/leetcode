# ============================================================================
# 3451. 查找无效的 IP 地址 - 方法一：条件过滤 + 分组计数
#
# 【算法思路】
# 合法 IPv4 地址必须恰好包含 4 个由 '.' 分隔的八位字节，且每个字节均为无前导零的 [0, 255] 整数。
# 筛选出不满足上述任一条件的无效 IP 记录，按 ip 分组统计出现次数 invalid_count，最后按 invalid_count 降序、ip 降序排序返回。
#
# 【图示推演】
# 无效判定示例:
#   「192.168.1.1」   -> 4 段且均在 [0,255] 无前导零 -> 合法
#   「256.1.2.3」     -> 首段 256 > 255 -> 无效
#   「192.168.001.1」 -> 第 3 段含前导零 「001」 -> 无效
#   「192.168.1」     -> 仅 3 段 != 4 -> 无效
#
# 【复杂度分析】
# 时间复杂度：O(N log N)，过滤耗时 O(N)，分组与排序耗时 O(N log N)。
# 空间复杂度：O(N)，用于存储过滤与分组聚合结果。
# ============================================================================

import pandas as pd


def find_invalid_ips(logs: pd.DataFrame) -> pd.DataFrame:
    def is_valid_ip(ip: str) -> bool:
        octets = ip.split(".")
        # 检查是否恰好由 4 个八位字节组成
        if len(octets) != 4:
            return False
        for octet in octets:
            if not octet.isdigit():
                return False
            value = int(octet)
            # 检查数值是否在 [0, 255] 且不含前导零（octet == str(value)）
            if not 0 <= value <= 255 or octet != str(value):
                return False
        return True

    logs["is_valid"] = logs["ip"].apply(is_valid_ip)
    invalid_ips = logs[~logs["is_valid"]]
    invalid_count = invalid_ips["ip"].value_counts().reset_index()
    invalid_count.columns = ["ip", "invalid_count"]
    # 对无效 IP 计数并按 invalid_count、ip 降序排序
    result = invalid_count.sort_values(
        by=["invalid_count", "ip"], ascending=[False, False]
    )
    return result
