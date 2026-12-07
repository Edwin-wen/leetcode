// clang-format off
// ============================================================================
// 3679. 使库存平衡的最少丢弃次数 - 方法一：模拟 + 滑动窗口
//
// 【算法思路】
// 1. 使用哈希表 cnt 维护当前长度为 w 的滑动窗口内每种被保留物品的数量，使用数组 marked 记录每天到达的物品是否被保留（1 表示保留，0 表示丢弃）。
// 2. 从左到右遍历每一天 i：若 i >= w，则第 i - w 天的物品滑出窗口，将其计数减去 marked[i - w]。
// 3. 若当前物品 x 在窗口内的保留次数已达到 m，则必须丢弃（ans++）；否则保留它（marked[i] = 1, cnt[x]++）。
//
// 【图示推演】
// 示例: arrivals = [1, 2, 3, 3, 3, 4], w = 3, m = 2
//   i=0(x=1): 窗口[1]       cnt={1:1}      -> 保留, marked[0]=1
//   i=1(x=2): 窗口[1,2]     cnt={1:1,2:1}  -> 保留, marked[1]=1
//   i=2(x=3): 窗口[1,2,3]   cnt={1:1,2:1,3:1} -> 保留, marked[2]=1
//   i=3(x=3): 1滑出, 窗口[2,3,3] cnt[3]=1<2 -> 保留, marked[3]=1, cnt[3]=2
//   i=4(x=3): 2滑出, 窗口[3,3,3] cnt[3]=2>=2 -> 丢弃(ans=1), marked[4]=0
//   i=5(x=4): 3滑出, 窗口[3,3,4] cnt[4]=0<2 -> 保留, 最终 ans=1
//
// 【复杂度分析】
// 时间复杂度：O(n)，其中 n 为数组长度，每个元素进出窗口各一次。
// 空间复杂度：O(n)，哈希表与标记数组最多占用 O(n) 空间。
// ============================================================================
// clang-format on

class Solution {
    public int minArrivalsToDiscard(int[] arrivals, int w, int m) {
        // 哈希表记录当前窗口内各类型被保留物品的数量
        Map<Integer, Integer> cnt = new HashMap<>();
        int n = arrivals.length;
        int[] marked = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            int x = arrivals[i];
            // 窗口已满时，移除滑出窗口的左侧物品（仅当其被保留过）
            if (i >= w) {
                int prev = arrivals[i - w];
                cnt.merge(prev, -marked[i - w], Integer::sum);
            }
            // 若当前类型在窗口内已达上限 m，则必须丢弃
            if (cnt.getOrDefault(x, 0) >= m) {
                ans++;
            } else {
                // 否则保留当前物品并更新窗口计数
                marked[i] = 1;
                cnt.merge(x, 1, Integer::sum);
            }
        }
        return ans;
    }
}
