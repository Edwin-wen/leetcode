// clang-format off
// ============================================================================
// 1109. 航班预订统计 - 方法二：树状数组 + 差分思想
// 【题目描述】
// 这里有 n 个航班，它们分别从 1 到 n 进行编号。
//
// 有一份航班预订表 bookings ，表中第 i 条预订记录 bookings[i] = [first_i, last_i, seats_i] 意味着在从 first_i 到 last_i （包含 first_i 和 last_i ）的 每个航班 上预订了 seats_i 个座位。
//
// 请你返回一个长度为 n 的数组 answer，里面的元素是每个航班预定的座位总数。
//
// 示例 1：
//
// 输入：bookings = [[1,2,10],[2,3,20],[2,5,25]], n = 5
// 输出：[10,55,45,25,25]
// 解释：
// 航班编号 1 2 3 4 5
// 预订记录 1 ： 10 10
// 预订记录 2 ： 20 20
// 预订记录 3 ： 25 25 25 25
// 总座位数： 10 55 45 25 25
// 因此，answer = [10,55,45,25,25]
//
// 示例 2：
//
// 输入：bookings = [[1,2,10],[2,2,15]], n = 2
// 输出：[10,25]
// 解释：
// 航班编号 1 2
// 预订记录 1 ： 10 10
// 预订记录 2 ： 15
// 总座位数： 10 25
// 因此，answer = [10,25]
//
// 提示：
//
// - 1 <= n <= 2 * 10^4
//
// - 1 <= bookings.length <= 2 * 10^4
//
// - bookings[i].length == 3
//
// - 1 <= first_i <= last_i <= n
//
// - 1 <= seats_i <= 10^4
//
// 【算法思路】
// 结合差分思想与树状数组（Binary Indexed Tree）：对每条预订 [first, last, seats]，在树状数组的 first 位置单点加 seats，在 last + 1 位置单点减 seats。
// 树状数组支持 O(log n) 的单点更新与前缀和查询，最终对每个位置 i = 1..n 查询前缀和，即得到第 i 个航班的座位总数。
// 【图示推演】
// 树状数组维护差分序列（1-based）：
// update(first, +seats)   ──> 沿 x += x & -x 向上更新节点 c[x]
// update(last+1, -seats)  ──> 沿 x += x & -x 抵消区间右端之后的增量
// query(i)                ──> 沿 x -= x & -x 累加前缀和，得第 i 个航班座位数
// 【复杂度分析】
// 时间复杂度：O((m + n) log n)，其中 n 为航班数，m 为预订记录数。
// 空间复杂度：O(n)，用于存储树状数组 c。
// ============================================================================
// clang-format on

class Solution {
    public int[] corpFlightBookings(int[][] bookings, int n) {
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (var e : bookings) {
            int first = e[0], last = e[1], seats = e[2];
            // 在 first 位置单点加 seats
            tree.update(first, seats);
            // 在 last+1 位置单点减 seats
            tree.update(last + 1, -seats);
        }
        int[] ans = new int[n];
        for (int i = 0; i < n; ++i) {
            // 查询位置 i+1 的前缀和作为航班座位数
            ans[i] = tree.query(i + 1);
        }
        return ans;
    }
}

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int delta) {
        while (x <= n) {
            c[x] += delta;
            // 通过 lowbit 向上更新树状数组
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            // 通过 lowbit 向下累加前缀和
            x -= x & -x;
        }
        return s;
    }
}