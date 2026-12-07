// clang-format off
// ============================================================================
// 2671. 频率跟踪器 - 方法一：双哈希表
//
// 【题目描述】
// 请你设计并实现一个能够对其中的值进行跟踪的数据结构，并支持对频率相关查询进行应答。
//
// 实现 FrequencyTracker 类：
//
// - FrequencyTracker()：使用一个空数组初始化 FrequencyTracker 对象。
//
// - void add(int number)：添加一个 number 到数据结构中。
//
// - void deleteOne(int number)：从数据结构中删除一个 number 。数据结构 可能不包含 number ，在这种情况下不删除任何内容。
//
// - bool hasFrequency(int frequency): 如果数据结构中存在出现 frequency 次的数字，则返回 true，否则返回 false。
//
// 示例 1：
//
// 输入
// ["FrequencyTracker", "add", "add", "hasFrequency"]
// [[], [3], [3], [2]]
// 输出
// [null, null, null, true]
//
// 解释
// FrequencyTracker frequencyTracker = new FrequencyTracker();
// frequencyTracker.add(3); // 数据结构现在包含 [3]
// frequencyTracker.add(3); // 数据结构现在包含 [3, 3]
// frequencyTracker.hasFrequency(2); // 返回 true ，因为 3 出现 2 次
//
// 示例 2：
//
// 输入
// ["FrequencyTracker", "add", "deleteOne", "hasFrequency"]
// [[], [1], [1], [1]]
// 输出
// [null, null, null, false]
//
// 解释
// FrequencyTracker frequencyTracker = new FrequencyTracker();
// frequencyTracker.add(1); // 数据结构现在包含 [1]
// frequencyTracker.deleteOne(1); // 数据结构现在为空 []
// frequencyTracker.hasFrequency(1); // 返回 false ，因为数据结构为空
//
// 示例 3：
//
// 输入
// ["FrequencyTracker", "hasFrequency", "add", "hasFrequency"]
// [[], [2], [3], [1]]
// 输出
// [null, false, null, true]
//
// 解释
// FrequencyTracker frequencyTracker = new FrequencyTracker();
// frequencyTracker.hasFrequency(2); // 返回 false ，因为数据结构为空
// frequencyTracker.add(3); // 数据结构现在包含 [3]
// frequencyTracker.hasFrequency(1); // 返回 true ，因为 3 出现 1 次
//
// 提示：
//
// - 1 <= number <= 10^5
//
// - 1 <= frequency <= 10^5
//
// - 最多调用 add、deleteOne 和 hasFrequency 共计 2 * 10^5 次
//
// 【算法思路】
// 维护两个哈希表：cnt[x] 记录数字 x 当前出现的次数，freq[f] 记录「出现次数恰好为 f」的不同数字有多少个。
// 在 add 或 deleteOne 修改 cnt[number] 前，先把旧频次在 freq 中的计数减 1，更新 cnt[number] 后再把新频次在 freq 中的计数加 1；hasFrequency(f) 只需 O(1) 判断 freq[f] > 0。
//
// 【图示推演】
// 初始：cnt = {}, freq = {}
// 1. add(3)          -> cnt[3]: 0->1, freq[0]--, freq[1]++ => freq[1]=1
// 2. add(3)          -> cnt[3]: 1->2, freq[1]--, freq[2]++ => freq[1]=0, freq[2]=1
// 3. hasFrequency(2) -> freq[2] == 1 > 0 => 返回 true
// 4. deleteOne(3)    -> cnt[3]: 2->1, freq[2]--, freq[1]++ => freq[2]=0, freq[1]=1
//
// 【复杂度分析】
// - 时间复杂度：O(1)，add、deleteOne、hasFrequency 均为常数次哈希表操作。
// - 空间复杂度：O(n)，n 为不同数字的个数。
// ============================================================================
// clang-format on

class FrequencyTracker {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Map<Integer, Integer> freq = new HashMap<>();

    public FrequencyTracker() {
    }

    public void add(int number) {
        // 先扣除旧频次的计数，再累加数字次数与新频次计数
        freq.merge(cnt.getOrDefault(number, 0), -1, Integer::sum);
        cnt.merge(number, 1, Integer::sum);
        freq.merge(cnt.get(number), 1, Integer::sum);
    }

    public void deleteOne(int number) {
        // 只有 number 存在时才执行删除并同步更新双哈希表
        if (cnt.getOrDefault(number, 0) > 0) {
            freq.merge(cnt.get(number), -1, Integer::sum);
            cnt.merge(number, -1, Integer::sum);
            freq.merge(cnt.get(number), 1, Integer::sum);
        }
    }

    public boolean hasFrequency(int frequency) {
        // 判断是否存在至少一个数字的出现次数等于 frequency
        return freq.getOrDefault(frequency, 0) > 0;
    }
}

/**
 * Your FrequencyTracker object will be instantiated and called as such:
 * FrequencyTracker obj = new FrequencyTracker();
 * obj.add(number);
 * obj.deleteOne(number);
 * boolean param_3 = obj.hasFrequency(frequency);
 */