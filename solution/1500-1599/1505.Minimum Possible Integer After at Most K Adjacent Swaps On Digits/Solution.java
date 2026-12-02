// clang-format off
// ============================================================================
// 1505. 最多 K 次交换相邻数位后得到的最小整数 - 方法一：贪心算法 + 树状数组
// 【算法思路】
// 按高位到低位贪心构造答案：对当前目标位置 i，依次尝试数字 v = 0..9 的最早未用原位置 j。若将 j 移动到位置 i 所需交换次数 dist <= k，则选用该数字并扣减 k。
// 原位置 j 在被前面若干操作移动后，实际位置等于 j 加上其右侧已被提前移走的数位个数（即 tree.query(n) - tree.query(j)），因此 dist = tree.query(n) - tree.query(j) + j - i，用树状数组在 O(log n) 内维护即可。
// 【图示推演】
// num = 「4321」, k = 4, pos = {1:[4], 2:[3], 3:[2], 4:[1]}
// i=1: 尝试 v=1(j=4), dist = 0 + 4 - 1 = 3 <= 4 -> 选 1, k=1, update(4, 1)
// i=2: 尝试 v=2(j=3), 右侧4已移走 -> dist = 1 + 3 - 2 = 2 > 1; 尝试 v=3(j=2), dist = 1 + 2 - 2 = 1 <= 1 -> 选 3, k=0
// 剩余 k=0 按原序取 4, 2 -> 最终结果 「1342」
// 【复杂度分析】
// 时间复杂度：O(n log n)，空间复杂度：O(n)，其中 n 为字符串长度。
// ============================================================================
// clang-format on

class Solution {
    public String minInteger(String num, int k) {
        Queue<Integer>[] pos = new Queue[10];
        for (int i = 0; i < 10; ++i) {
            pos[i] = new ArrayDeque<>();
        }
        int n = num.length();
        for (int i = 0; i < n; ++i) {
            // 用 10 个队列按顺序保存每个数字 0..9 的 1-based 下标
            pos[num.charAt(i) - '0'].offer(i + 1);
        }
        StringBuilder ans = new StringBuilder();
        BinaryIndexedTree tree = new BinaryIndexedTree(n);
        for (int i = 1; i <= n; ++i) {
            for (int v = 0; v < 10; ++v) {
                if (!pos[v].isEmpty()) {
                    Queue<Integer> q = pos[v];
                    int j = q.peek();
                    // 通过树状数组求右侧已移走数位个数，进而得到实际交换代价 dist
                    int dist = tree.query(n) - tree.query(j) + j - i;
                    if (dist <= k) {
                        k -= dist;
                        q.poll();
                        ans.append(v);
                        // 标记原位置 j 已被移至前面，后续计算偏移量
                        tree.update(j, 1);
                        break;
                    }
                }
            }
        }
        return ans.toString();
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
            x += lowbit(x);
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            s += c[x];
            x -= lowbit(x);
        }
        return s;
    }

    public static int lowbit(int x) {
        return x & -x;
    }
}