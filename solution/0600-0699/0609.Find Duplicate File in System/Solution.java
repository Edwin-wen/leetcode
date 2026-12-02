// clang-format off
// ============================================================================
// 609. 在系统中查找重复文件 - 方法一：哈希表
//
// 【算法思路】
// 题目中每个目录字符串以空格分隔目录路径和若干「文件名(内容)」条目。利用哈希表以文件内容为键、完整文件路径列表为值进行聚合。
// 遍历结束后，哈希表中对应列表长度大于 1 的桶即表示内容完全相同的重复文件组。
//
// 【图示推演】
// paths = [「root/a 1.txt(abcd) 2.txt(efgh)」, 「root/c 3.txt(abcd)」]
//   解析并写入哈希表 d[content]:
//     「abcd」 -> [「root/a/1.txt」, 「root/c/3.txt」]  (长度 2 > 1)
//     「efgh」 -> [「root/a/2.txt」]                   (长度 1, 忽略)
//   输出: [[「root/a/1.txt」, 「root/c/3.txt」]]
//
// 【复杂度分析】
// 时间复杂度 O(L)，空间复杂度 O(L)，其中 L 为 paths 中所有字符串的总字符长度。
// ============================================================================
// clang-format on

class Solution {
    public List<List<String>> findDuplicate(String[] paths) {
        Map<String, List<String>> d = new HashMap<>();
        for (String p : paths) {
            // 按空格分割目录前缀与各文件描述
            String[] ps = p.split(" ");
            for (int i = 1; i < ps.length; ++i) {
                int j = ps[i].indexOf('(');
                // 定位左括号截取文件内容作为哈希表键
                String content = ps[i].substring(j + 1, ps[i].length() - 1);
                String name = ps[0] + '/' + ps[i].substring(0, j);
                // 拼接完整文件路径并归类到相同内容的列表中
                d.computeIfAbsent(content, k -> new ArrayList<>()).add(name);
            }
        }
        List<List<String>> ans = new ArrayList<>();
        for (var e : d.values()) {
            // 收集大小超过 1 的重复文件分组
            if (e.size() > 1) {
                ans.add(e);
            }
        }
        return ans;
    }
}