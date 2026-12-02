// clang-format off
// ============================================================================
// 726. 原子的数量 - 方法一：逆序扫描 + 栈维护括号倍数
//
// 【算法思路】
// 由于下标系数总是写在原子或右括号右侧，采用从右向左逆序扫描可以直接在进入括号前获知外层倍数。
// 遇到数字时解析完整整数 freq；遇到右括号「)」时将当前 multiplier 压栈并乘以 max(freq, 1)，清零 freq。
// 遇到左括号「(」时弹栈恢复外层倍数；遇到小写或大写字母时拼出完整原子名，将 max(freq, 1) * multiplier 计入哈希表。
// 最后提取所有原子名按字典序排序，输出原子名及大于 1 的计数。
//
// 【图示推演】
// formula = 「Mg(OH)2」, 初始 multiplier = 1, freq = 0, stk = []
// i=6 「2」 -> freq = 2
// i=5 「)」 -> stk.push(1), multiplier = 1*2 = 2, freq = 0
// i=4 「H」 -> cnt[H] += 1*2 = 2;  i=3 「O」 -> cnt[O] += 1*2 = 2
// i=2 「(」 -> multiplier = stk.pop() = 1
// i=1..0 「Mg」 -> cnt[Mg] += 1*1 = 1 -> 排序输出 「H2MgO2」
//
// 【复杂度分析】
// 时间复杂度 O(n + k log k)，空间复杂度 O(n)，其中 n 为化学式长度，k 为不同原子种类数。
// ============================================================================
// clang-format on

class Solution {
    public String countOfAtoms(String formula) {
        Map<String, Integer> map = new HashMap<>();
        int[] stack = new int[1000];
        int top = 0, multiplier = 1, freq = 0;
        char[] c = formula.toCharArray();
        for (int i = c.length - 1; i >= 0; i--) {
            if (c[i] >= 'a' && c[i] <= 'z') {
                // 当前字符为小写字母时左移索引定位大写首字母
                int end = i--;
                while (i >= 0 && c[i] >= 'a' && c[i] <= 'z') i--;
                String key = new String(c, i, end - i + 1);
                // 累加该原子在当前括号嵌套倍数下的总数量
                map.put(key, map.getOrDefault(key, 0) + Math.max(freq, 1) * multiplier);
                freq = 0;
            } else if (c[i] >= 'A' && c[i] <= 'Z') {
                String key = new String(c, i, 1);
                map.put(key, map.getOrDefault(key, 0) + Math.max(freq, 1) * multiplier);
                freq = 0;
            } else if (c[i] >= '0' && c[i] <= '9') {
                freq = c[i] - '0';
                int p = 10;
                // 逆序按十进制权值 p 还原多位数下标
                while (i - 1 >= 0 && c[i - 1] >= '0' && c[i - 1] <= '9') {
                    freq += p * (c[--i] - '0');
                    p *= 10;
                }
            } else if (c[i] == ')') {
                // 遇右括号保存当前 multiplier 到栈并更新嵌套倍数
                stack[top++] = multiplier;
                multiplier *= Math.max(freq, 1);
                freq = 0;
            } else {
                // 遇左括号弹栈恢复上一层的 multiplier
                multiplier = stack[--top];
            }
        }
        List<String> keys = new ArrayList<>(map.keySet());
        Collections.sort(keys);
        StringBuilder sb = new StringBuilder();
        for (String key : keys) {
            sb.append(key);
            int f = map.get(key);
            if (f > 1) sb.append(f);
        }
        return sb.toString();
    }
}
