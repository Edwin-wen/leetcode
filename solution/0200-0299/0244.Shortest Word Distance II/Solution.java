// clang-format off
// ============================================================================
// 244. 最短单词距离 II - 方法一：哈希表 + 双指针归并
//
// 【题目描述】
// 请设计一个类，使该类的构造函数能够接收一个字符串数组。然后再实现一个方法，该方法能够分别接收两个单词，并返回列表中这两个单词之间的最短距离。
//
// 实现 WordDistanc 类:
//
// - WordDistance(String[] wordsDict) 用字符串数组 wordsDict 初始化对象。
//
// - int shortest(String word1, String word2) 返回数组 worddict 中 word1 和 word2 之间的最短距离。
//
// 示例 1:
//
// 输入:
// ["WordDistance", "shortest", "shortest"]
// [[["practice", "makes", "perfect", "coding", "makes"]], ["coding", "practice"], ["makes", "coding"]]
// 输出:
// [null, 3, 1]
//
// 解释：
// WordDistance wordDistance = new WordDistance(["practice", "makes", "perfect", "coding", "makes"]);
// wordDistance.shortest("coding", "practice"); // 返回 3
// wordDistance.shortest("makes", "coding"); // 返回 1
//
// 注意:
//
// - 1 <= wordsDict.length <= 3 * 10^4
//
// - 1 <= wordsDict[i].length <= 10
//
// - wordsDict[i] 由小写英文字母组成
//
// - word1 和 word2 在数组 wordsDict 中
//
// - word1 != word2
//
// - shortest 操作次数不大于 5000
//
// 【算法思路】
// 构造函数中按序扫描 wordsDict，用哈希表 d 记录每个单词出现的所有下标列表；由于按索引递增顺序插入，每个单词对应的下标列表天然严格递增。
// 调用 shortest(word1, word2) 时，取出两个有序下标列表 a 和 b，使用双指针 i、j 类似归并排序的方式推进：每次计算 |a[i] - b[j]| 更新最小值，并将指向较小下标的指针右移一位以尝试缩小差值。
//
// 【图示推演】
// 以 wordsDict = [「practice」, 「makes」, 「perfect」, 「coding」, 「makes」] 为例：
//   构造哈希表：d[「makes」]=[1, 4], d[「coding」]=[3]
//   查询 shortest(「makes」, 「coding」)：
//     i=0 (a[0]=1), j=0 (b[0]=3): |1-3|=2 -> ans=2; a[0]<=b[0] => i++ (i=1)
//     i=1 (a[1]=4), j=0 (b[0]=3): |4-3|=1 -> ans=1; a[1]>b[0]  => j++ (结束)
//   返回 1
//
// 【复杂度分析】
// 时间复杂度：初始化 O(n * L)，单次查询 O(k1 + k2)，其中 k1、k2 为两词在字典中的出现次数。
// 空间复杂度：O(n * L)，哈希表存储全部单词及其下标列表。
// ============================================================================
// clang-format on

class WordDistance {
    private Map<String, List<Integer>> d = new HashMap<>();

    public WordDistance(String[] wordsDict) {
        // 构建单词到有序下标列表的映射表
        for (int i = 0; i < wordsDict.length; ++i) {
            d.computeIfAbsent(wordsDict[i], k -> new ArrayList<>()).add(i);
        }
    }

    public int shortest(String word1, String word2) {
        List<Integer> a = d.get(word1), b = d.get(word2);
        int ans = 0x3f3f3f3f;
        int i = 0, j = 0;
        // 双指针归并求两有序列表元素的最小绝对差
        while (i < a.size() && j < b.size()) {
            ans = Math.min(ans, Math.abs(a.get(i) - b.get(j)));
            // 较小位置指针前进，丢弃不可能产生更优解的配对
            if (a.get(i) <= b.get(j)) {
                ++i;
            } else {
                ++j;
            }
        }
        return ans;
    }
}

/**
 * Your WordDistance object will be instantiated and called as such:
 * WordDistance obj = new WordDistance(wordsDict);
 * int param_1 = obj.shortest(word1,word2);
 */