// clang-format off
// ============================================================================
// 1626. 无矛盾的最佳球队 - 方法二：排序 + 树状数组
// 【算法思路】
// 与方法一相同，先将球员按 (score, age) 升序排序，问题转化为求年龄不超过当前球员 age 的历史最大总分，再加上当前 score。
// 利用树状数组（BIT）按年龄下标维护前缀最大值：对每位球员，先查询 query(age) 得到年龄 <= age 的最大得分，再加上 score 后通过 update(age, val) 更新树状数组，最终返回 query(max_age)。
// 【图示推演】
// 以排序后 arr = [(4,2), (5,1), (5,1), (6,2)] 为例：
// (4,2): query(2)=0 -> update(2, 4)
// (5,1): query(1)=0 -> update(1, 5)；(5,1): query(1)=5 -> update(1, 10)
// (6,2): query(2)=10 -> update(2, 16) -> 最终 query(2) = 16
// 【复杂度分析】
// 时间复杂度：O(n (log n + log m))，其中 m 为最大年龄，每次查询与更新耗时 O(log m)。
// 空间复杂度：O(n + m)，存储排序数组与树状数组。
// ============================================================================
// clang-format on

class BinaryIndexedTree {
    private int n;
    private int[] c;

    public BinaryIndexedTree(int n) {
        this.n = n;
        c = new int[n + 1];
    }

    public void update(int x, int val) {
        while (x <= n) {
            // 树状数组维护前缀最大值
            c[x] = Math.max(c[x], val);
            x += x & -x;
        }
    }

    public int query(int x) {
        int s = 0;
        while (x > 0) {
            // 查询年龄不超过 x 的历史最高总分
            s = Math.max(s, c[x]);
            x -= x & -x;
        }
        return s;
    }
}

class Solution {
    public int bestTeamScore(int[] scores, int[] ages) {
        int n = ages.length;
        int[][] arr = new int[n][2];
        for (int i = 0; i < n; ++i) {
            arr[i] = new int[] {scores[i], ages[i]};
        }
        Arrays.sort(arr, (a, b) -> a[0] == b[0] ? a[1] - b[1] : a[0] - b[0]);
        int m = 0;
        for (int age : ages) {
            m = Math.max(m, age);
        }
        BinaryIndexedTree tree = new BinaryIndexedTree(m);
        for (int[] x : arr) {
            // 将当前球员得分叠加到最优前缀并更新 BIT
            tree.update(x[1], x[0] + tree.query(x[1]));
        }
        return tree.query(m);
    }
}