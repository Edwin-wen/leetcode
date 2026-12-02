# ============================================================================
# 726. 原子的数量 - 方法一：逆序扫描 + 栈维护括号倍数
#
# 【算法思路】
# 由于下标系数总是写在原子或右括号右侧，采用从右向左逆序扫描可以直接在进入括号前获知外层倍数。
# 遇到数字时解析完整整数 freq；遇到右括号「)」时将当前 multiplier 压栈并乘以 max(freq, 1)，清零 freq。
# 遇到左括号「(」时弹栈恢复外层倍数；遇到小写或大写字母时拼出完整原子名，将 max(freq, 1) * multiplier 计入哈希表。
# 最后提取所有原子名按字典序排序，输出原子名及大于 1 的计数。
#
# 【图示推演】
# formula = 「Mg(OH)2」, 初始 multiplier = 1, freq = 0, stk = []
# i=6 「2」 -> freq = 2
# i=5 「)」 -> stk.push(1), multiplier = 1*2 = 2, freq = 0
# i=4 「H」 -> cnt[H] += 1*2 = 2;  i=3 「O」 -> cnt[O] += 1*2 = 2
# i=2 「(」 -> multiplier = stk.pop() = 1
# i=1..0 「Mg」 -> cnt[Mg] += 1*1 = 1 -> 排序输出 「H2MgO2」
#
# 【复杂度分析】
# 时间复杂度 O(n + k log k)，空间复杂度 O(n)，其中 n 为化学式长度，k 为不同原子种类数。
# ============================================================================

class Solution:
    def countOfAtoms(self, formula: str) -> str:
        cnt = defaultdict(int)
        stack = []
        multiplier, freq = 1, 0
        i = len(formula) - 1
        while i >= 0:
            c = formula[i]
            if c.islower():
                # 遇到小写字母时向左回退，直到定位到原子首字母的大写字符
                end = i
                i -= 1
                while i >= 0 and formula[i].islower():
                    i -= 1
                # 将当前原子的个数按当前嵌套倍数累加进字典并清零 freq
                cnt[formula[i : end + 1]] += max(freq, 1) * multiplier
                freq = 0
            elif c.isupper():
                cnt[c] += max(freq, 1) * multiplier
                freq = 0
            elif c.isdigit():
                freq = ord(c) - 48
                p = 10
                # 逆序读取连续数字字符，按 10 的幂次拼出下标 freq
                while i - 1 >= 0 and formula[i - 1].isdigit():
                    i -= 1
                    freq += p * (ord(formula[i]) - 48)
                    p *= 10
            elif c == ')':
                # 进入右括号作用域前保存倍数，并乘以括号右边的系数
                stack.append(multiplier)
                multiplier *= max(freq, 1)
                freq = 0
            else:
                # 离开左括号作用域时弹栈恢复之前的倍数
                multiplier = stack.pop()
            i -= 1
        ans = []
        for key in sorted(cnt):
            ans.append(key)
            if cnt[key] > 1:
                ans.append(str(cnt[key]))
        return ''.join(ans)
