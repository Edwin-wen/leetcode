// clang-format off
// ============================================================================
// 3907. 统计具有相反奇偶性的较小元素 - 方法一：有序列表或树状数组
// 【算法思路】
// 从右向左遍历数组 nums，使已处理元素恰好为当前下标 i 右侧的所有元素。
// 按奇偶性分别维护两个数据结构（有序列表或离散化后的树状数组）：对当前元素 nums[i]，在相反奇偶性集合中统计严格小于 nums[i] 的元素个数，再将 nums[i] 加入自身奇偶性集合。
// 【图示推演】
// 以 nums = [5, 2, 4, 1, 3] 为例，从右向左扫描：
// i=4(3,奇): 偶集合={}      -> ans[4]=0, 奇集合={3}
// i=3(1,奇): 偶集合={}      -> ans[3]=0, 奇集合={1,3}
// i=2(4,偶): 奇集合={1,3}   -> 小于4有2个 -> ans[2]=2, 偶集合={4}
// i=1(2,偶): 奇集合={1,3}   -> 小于2有1个 -> ans[1]=1, 偶集合={2,4}
// i=0(5,奇): 偶集合={2,4}   -> 小于5有2个 -> ans[0]=2
// 【复杂度分析】
// 时间复杂度：O(n log n)，每个元素执行一次查询与一次更新。
// 空间复杂度：O(n)，用于存储离散化数组与树状数组（或有序列表）。
//
// 【语言实现说明】
// 本实现采用排序去重离散化 + 两棵树状数组（BinaryIndexedTree）分别维护偶数和奇数的频次前缀和。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    int n;
    int[] c;

    BinaryIndexedTree(int n) {
        this.n = n;
        this.c = new int[n + 1];
    }

    void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            x += x & -x;
        }
    }

    int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int[] countSmallerOppositeParity(int[] nums) {
        int n = nums.length;
        int[] sorted = nums.clone();
        // 排序并原地去重以完成值域离散化
        Arrays.sort(sorted);
        int m = 0;
        for (int i = 0; i < n; i++) {
            if (i == 0 || sorted[i] != sorted[i - 1]) {
                sorted[m++] = sorted[i];
            }
        }
        // 两棵树状数组分别维护偶数(0)和奇数(1)的频次
        BinaryIndexedTree[] bit = {new BinaryIndexedTree(m), new BinaryIndexedTree(m)};
        int[] ans = new int[n];
        for (int i = n - 1; i >= 0; --i) {
            int x = Arrays.binarySearch(sorted, 0, m, nums[i]) + 1;
            // 查询相反奇偶性树状数组中严格小于当前值的个数
            ans[i] = bit[nums[i] & 1 ^ 1].query(x - 1);
            // 将当前值的离散化排名加入对应奇偶性的树状数组
            bit[nums[i] & 1].update(x, 1);
        }
        return ans;
    }
}
