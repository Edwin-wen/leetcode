// ============================================================================
// 2671. 频率跟踪器 - 方法一：双哈希表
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

class FrequencyTracker {
    private cnt: Map<number, number>;
    private freq: Map<number, number>;

    constructor() {
        this.cnt = new Map();
        this.freq = new Map();
    }

    add(number: number): void {
        const f = this.cnt.get(number) || 0;
        // 扣除旧频次 f 的计数，更新 cnt 后将新频次 f+1 计数加 1
        this.freq.set(f, (this.freq.get(f) || 0) - 1);
        this.cnt.set(number, f + 1);
        this.freq.set(f + 1, (this.freq.get(f + 1) || 0) + 1);
    }

    deleteOne(number: number): void {
        const f = this.cnt.get(number) || 0;
        // 仅当 number 出现次数大于 0 时才执行删除并更新频次表
        if (f > 0) {
            this.freq.set(f, (this.freq.get(f) || 0) - 1);
            this.cnt.set(number, f - 1);
            this.freq.set(f - 1, (this.freq.get(f - 1) || 0) + 1);
        }
    }

    hasFrequency(frequency: number): boolean {
        // 直接检查频次表中 frequency 对应的数量是否大于 0
        return (this.freq.get(frequency) || 0) > 0;
    }
}

/**
 * Your FrequencyTracker object will be instantiated and called as such:
 * var obj = new FrequencyTracker()
 * obj.add(number)
 * obj.deleteOne(number)
 * var param_3 = obj.hasFrequency(frequency)
 */
