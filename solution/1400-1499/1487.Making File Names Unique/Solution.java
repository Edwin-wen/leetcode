// clang-format off
// ============================================================================
// 1487. 保证文件名唯一 - 方法一：哈希表
//
// 【算法思路】
// 1. 使用哈希表 d 记录已存在的文件名及其下一次可尝试的最小正整数后缀编号 k。
// 2. 遍历 names 中的每个文件名 name：
//    - 若 name 已存在于 d 中，从 k = d[name] 开始递增探测，直到 name(k) 不在 d 中；更新原前缀 d[name] 的下一次编号，并将当前文件名改为 name(k)。
//    - 将最终确定的文件名登记到 d 中，令 d[最终名] = 1。
// 3. 由于每个前缀的探测指针 k 单调递增，避免了对同一前缀反复从 1 开始探测导致的超时。
//
// 【图示推演】
// 示例：names = [「gta」, 「gta(1)」, 「gta」, 「avalon」]
//   「gta」   : 未占用 -> d[「gta」]=1, 输出 「gta」
//   「gta(1)」: 未占用 -> d[「gta(1)」]=1, 输出 「gta(1)」
//   「gta」   : 已占用, k=1 -> 「gta(1)」已占用 -> k=2 未占用 -> d[「gta」]=2/3, d[「gta(2)」]=1, 输出 「gta(2)」
//   「avalon」: 未占用 -> d[「avalon」]=1, 输出 「avalon」
//
// 【复杂度分析】
// - 时间复杂度：均摊 O(L)，L 为所有文件名长度之和，每次冲突探测都会消费一个已存在文件名。
// - 空间复杂度：O(L)，哈希表存储所有已分配的文件名。
// ============================================================================
// clang-format on

class Solution {
    public String[] getFolderNames(String[] names) {
        Map<String, Integer> d = new HashMap<>();
        for (int i = 0; i < names.length; ++i) {
            if (d.containsKey(names[i])) {
                int k = d.get(names[i]);
                // 顺次递增 k 直到找到未被占用的 name(k)
                while (d.containsKey(names[i] + "(" + k + ")")) {
                    ++k;
                }
                // 更新原前缀对应的探测起点 k
                d.put(names[i], k);
                names[i] += "(" + k + ")";
            }
            // 将最终确定的文件名加入哈希表
            d.put(names[i], 1);
        }
        return names;
    }
}