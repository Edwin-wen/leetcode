// clang-format off
// ============================================================================
// 900. RLE 迭代器 - 方法一：维护两个指针
//
// 【算法思路】
// 游程次数和每次消耗个数 n 均可达 10^9，不能展开数组也不能逐个扣减，因此直接在压缩编码数组上维护双指针。
// 指针 i 指向当前正在读取的游程对起始下标（encoding[i] 为次数，encoding[i + 1] 为数值），指针 j 记录当前段内已消耗的元素数量。
// 调用 next(n) 时循环判断：若当前段剩余量 encoding[i] - j 小于 n，则耗尽当前段（n 减去剩余量、i 前进 2、j 归零）；否则本段足够消耗，将 j 加 n 并返回 encoding[i + 1]。若 i 越界则返回 -1。
//
// 【图示推演】
// encoding = [3, 8, 0, 9, 2, 5]，初始 i = 0, j = 0：
// next(2): 段[3,8] 剩余 3-0=3 >= 2 -> j=2, 返回 8
// next(1): 段[3,8] 剩余 3-2=1 >= 1 -> j=3, 返回 8
// next(1): 段[3,8] 剩余 0 < 1 -> n=1, i=2, j=0
//          段[0,9] 剩余 0 < 1 -> n=1, i=4, j=0
//          段[2,5] 剩余 2 >= 1 -> j=1, 返回 5
// next(2): 段[2,5] 剩余 1 < 2 -> n=1, i=6 越界 -> 返回 -1
//
// 【复杂度分析】
// 时间复杂度 O(m + q)（双指针 i 最多前进 m/2 次），空间复杂度 O(m)（或 O(1) 若直接引用原数组），其中 m 为 encoding 长度，q 为 next 调用次数。
// ============================================================================
// clang-format on

class RLEIterator {
public:
    RLEIterator(vector<int>& encoding) {
        this->encoding = encoding;
    }

    int next(int n) {
        while (i < encoding.size()) {
            // 当前游程段剩余元素不足 n 个时，整段耗尽并跳到下一组游程对
            if (encoding[i] - j < n) {
                n -= (encoding[i] - j);
                i += 2;
                j = 0;
            } else {
                // 当前游程段足以覆盖剩余的 n 个元素，推进段内偏移 j 并返回该段数值
                j += n;
                return encoding[i + 1];
            }
        }
        // 所有游程均已耗尽时返回 -1
        return -1;
    }

private:
    vector<int> encoding;
    int i = 0;
    int j = 0;
};

/**
 * Your RLEIterator object will be instantiated and called as such:
 * RLEIterator* obj = new RLEIterator(encoding);
 * int param_1 = obj->next(n);
 */