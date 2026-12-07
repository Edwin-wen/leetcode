// clang-format off
// ============================================================================
// 1487. 保证文件名唯一 - 方法一：哈希表
//
// 【题目描述】
// 给你一个长度为 n 的字符串数组 names 。你将会在文件系统中创建 n 个文件夹：在第 i 分钟，新建名为 names[i] 的文件夹。
//
// 由于两个文件 不能 共享相同的文件名，因此如果新建文件夹使用的文件名已经被占用，系统会以 (k) 的形式为新文件夹的文件名添加后缀，其中 k 是能保证文件名唯一的 最小正整数 。
//
// 返回长度为 n 的字符串数组，其中 ans[i] 是创建第 i 个文件夹时系统分配给该文件夹的实际名称。
//
// 示例 1：
//
// 输入：names = ["pes","fifa","gta","pes(2019)"]
// 输出：["pes","fifa","gta","pes(2019)"]
// 解释：文件系统将会这样创建文件名：
// "pes" --> 之前未分配，仍为 "pes"
// "fifa" --> 之前未分配，仍为 "fifa"
// "gta" --> 之前未分配，仍为 "gta"
// "pes(2019)" --> 之前未分配，仍为 "pes(2019)"
//
// 示例 2：
//
// 输入：names = ["gta","gta(1)","gta","avalon"]
// 输出：["gta","gta(1)","gta(2)","avalon"]
// 解释：文件系统将会这样创建文件名：
// "gta" --> 之前未分配，仍为 "gta"
// "gta(1)" --> 之前未分配，仍为 "gta(1)"
// "gta" --> 文件名被占用，系统为该名称添加后缀 (k)，由于 "gta(1)" 也被占用，所以 k = 2 。实际创建的文件名为 "gta(2)" 。
// "avalon" --> 之前未分配，仍为 "avalon"
//
// 示例 3：
//
// 输入：names = ["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece"]
// 输出：["onepiece","onepiece(1)","onepiece(2)","onepiece(3)","onepiece(4)"]
// 解释：当创建最后一个文件夹时，最小的正有效 k 为 4 ，文件名变为 "onepiece(4)"。
//
// 示例 4：
//
// 输入：names = ["wano","wano","wano","wano"]
// 输出：["wano","wano(1)","wano(2)","wano(3)"]
// 解释：每次创建文件夹 "wano" 时，只需增加后缀中 k 的值即可。
//
// 示例 5：
//
// 输入：names = ["kaido","kaido(1)","kaido","kaido(1)"]
// 输出：["kaido","kaido(1)","kaido(2)","kaido(1)(1)"]
// 解释：注意，如果含后缀文件名被占用，那么系统也会按规则在名称后添加新的后缀 (k) 。
//
// 提示：
//
// - 1 <= names.length <= 5 * 10^4
//
// - 1 <= names[i].length <= 20
//
// - names[i] 由小写英文字母、数字和/或圆括号组成。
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