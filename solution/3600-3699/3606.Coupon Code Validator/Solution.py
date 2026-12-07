# ============================================================================
# 3606. 优惠券校验器 - 方法一：模拟
#
# 【算法思路】
# 用哈希集合保存四个合法业务类别：electronics、grocery、pharmacy、restaurant（恰好按字典序排列）。
# 遍历所有优惠券，筛选同时满足 isActive[i] 为真、业务类别合法、且 code[i] 非空且仅含字母数字或下划线的下标加入 idx。
# 对有效下标按 (businessLine[i], code[i]) 升序排序，最后依次取出对应的 code[i] 返回。
#
# 【图示推演】
# 以 code = [「SAVE20」,「」,「PHARMA5」,「SAVE@20」] 为例：
# i=0: 激活+restaurant+合法字符 -> 有效
# i=1: code 为空 -> 无效；i=3: 含 '@' -> 无效
# i=2: 激活+pharmacy+合法字符 -> 有效
# 按 (businessLine, code) 排序：pharmacy < restaurant -> [「PHARMA5」, 「SAVE20」]
#
# 【复杂度分析】
# 时间复杂度 O(n log n + L)，空间复杂度 O(n)，其中 n 为优惠券数，L 为字符串总长。
# ============================================================================

class Solution:
    def validateCoupons(
        self, code: list[str], businessLine: list[str], isActive: list[bool]
    ) -> list[str]:
        def check(s: str) -> bool:
            if not s:
                return False
            for c in s:
                # 校验标识符仅包含字母、数字或下划线
                if not (c.isalpha() or c.isdigit() or c == "_"):
                    return False
            return True

        idx = []
        bs = {"electronics", "grocery", "pharmacy", "restaurant"}
        for i, (c, b, a) in enumerate(zip(code, businessLine, isActive)):
            # 同时校验激活状态、合法业务类别及标识符字符合法性
            if a and b in bs and check(c):
                idx.append(i)
        # 按 (businessLine, code) 字典序对有效下标排序
        idx.sort(key=lambda i: (businessLine[i], code[i]))
        return [code[i] for i in idx]
