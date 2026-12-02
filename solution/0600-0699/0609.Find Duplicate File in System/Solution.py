# ============================================================================
# 609. 在系统中查找重复文件 - 方法一：哈希表
#
# 【算法思路】
# 题目中每个目录字符串以空格分隔目录路径和若干「文件名(内容)」条目。利用哈希表以文件内容为键、完整文件路径列表为值进行聚合。
# 遍历结束后，哈希表中对应列表长度大于 1 的桶即表示内容完全相同的重复文件组。
#
# 【图示推演】
# paths = [「root/a 1.txt(abcd) 2.txt(efgh)」, 「root/c 3.txt(abcd)」]
#   解析并写入哈希表 d[content]:
#     「abcd」 -> [「root/a/1.txt」, 「root/c/3.txt」]  (长度 2 > 1)
#     「efgh」 -> [「root/a/2.txt」]                   (长度 1, 忽略)
#   输出: [[「root/a/1.txt」, 「root/c/3.txt」]]
#
# 【复杂度分析】
# 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为 paths 中所有字符串的总字符长度。
# ============================================================================

class Solution:
    def findDuplicate(self, paths: list[str]) -> list[list[str]]:
        d = defaultdict(list)
        for p in paths:
            # 按空白字符拆分目录与文件列表
            ps = p.split()
            for f in ps[1:]:
                i = f.find('(')
                # 分离文件名与括号内的文件内容
                name, content = f[:i], f[i + 1 : -1]
                d[content].append(ps[0] + '/' + name)
        # 仅返回包含至少两个重复文件路径的分组
        return [v for v in d.values() if len(v) > 1]
