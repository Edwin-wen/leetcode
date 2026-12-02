// clang-format off
// ============================================================================
// 391. 完美矩形 - 方法一：面积校验 + 顶点出现次数奇偶性
//
// 【算法思路】
// 若干小矩形能严丝合缝、无重叠地拼成一个大矩形，必须同时满足两个充要条件：
// 1）面积相等：所有小矩形的面积之和，等于全部矩形的外接大矩形包围盒 [minX, minY, maxX, maxY] 的面积（排除空隙与同向重叠）；
// 2）顶点匹配：统计所有小矩形的 4 个顶点的出现次数，
//    大矩形的 4 个外角顶点必须各出现恰好 1 次，其余所有内部顶点只能出现 2 次（两矩形边拼接）或 4 次（四矩形十字拼合）。
//    若有任何非外角顶点出现 1 次或 3 次，说明存在错位重叠或空洞。
//
// 【图示推演】
// 以两个并排单位正方形 [0,0,1,1] 和 [1,0,2,1] 拼成 [0,0,2,1] 为例：
//   面积和 = 1 + 1 = 2 == (2-0)*(1-0)；
//   顶点频次：(0,0):1, (0,1):1, (2,0):1, (2,1):1（大矩形四角均出现 1 次）；
//   内部共有拼接顶点 (1,0):2, (1,1):2（均为 2 次） -> 返回 true。
//
// 【复杂度分析】
// 时间复杂度：O(n)（使用有序映射如 C++ map 时为 O(n log n)），n 为矩形个数；空间复杂度：O(n)，用于记录顶点出现次数。
// ============================================================================
// clang-format on

class Solution {
    public boolean isRectangleCover(int[][] rectangles) {
        long area = 0;
        int minX = rectangles[0][0], minY = rectangles[0][1];
        int maxX = rectangles[0][2], maxY = rectangles[0][3];
        Map<Pair, Integer> cnt = new HashMap<>();

        for (int[] r : rectangles) {
            // 用 long 累加面积防止溢出，同时追踪最外围包围盒坐标
            area += (r[2] - r[0]) * 1L * (r[3] - r[1]);

            minX = Math.min(minX, r[0]);
            minY = Math.min(minY, r[1]);
            maxX = Math.max(maxX, r[2]);
            maxY = Math.max(maxY, r[3]);

            // 将当前小矩形的四个顶点频次分别加 1
            cnt.merge(new Pair(r[0], r[1]), 1, Integer::sum);
            cnt.merge(new Pair(r[0], r[3]), 1, Integer::sum);
            cnt.merge(new Pair(r[2], r[3]), 1, Integer::sum);
            cnt.merge(new Pair(r[2], r[1]), 1, Integer::sum);
        }

        // 校验面积守恒及包围盒四个顶角是否均只出现 1 次
        if (area != (long) (maxX - minX) * (maxY - minY)
            || cnt.getOrDefault(new Pair(minX, minY), 0) != 1
            || cnt.getOrDefault(new Pair(minX, maxY), 0) != 1
            || cnt.getOrDefault(new Pair(maxX, maxY), 0) != 1
            || cnt.getOrDefault(new Pair(maxX, minY), 0) != 1) {
            return false;
        }

        cnt.remove(new Pair(minX, minY));
        cnt.remove(new Pair(minX, maxY));
        cnt.remove(new Pair(maxX, maxY));
        cnt.remove(new Pair(maxX, minY));

        // 剔除大矩形四角后，验证其余顶点出现次数均为 2 或 4
        return cnt.values().stream().allMatch(c -> c == 2 || c == 4);
    }

    private static class Pair {
        final int first;
        final int second;

        Pair(int first, int second) {
            this.first = first;
            this.second = second;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Pair pair = (Pair) o;
            return first == pair.first && second == pair.second;
        }

        @Override
        public int hashCode() {
            return Objects.hash(first, second);
        }
    }
}