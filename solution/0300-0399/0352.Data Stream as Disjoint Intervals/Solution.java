// clang-format off
// ============================================================================
// 352. 将数据流变为多个不相交区间 - 方法一：有序映射维护区间
//
// 【算法思路】
// 使用有序映射（C++ map、Java TreeMap、Python SortedDict）以区间左端点为键维护所有互不相交且不相邻的有序区间 [start, end]。
// 每次插入新数字 val 时，在有序映射中定位小于等于 val 的最大左端点区间 l 与大于 val 的最小左端点区间 r，分四种情况处理：
// 1）l.end + 1 == val 且 r.start - 1 == val：val 恰好把左右两段连成一体，合并 l 与 r 并删除 r；
// 2）val <= l.end + 1：val 已被 l 覆盖或紧邻 l 右侧，将 l.end 更新为 max(val, l.end)；
// 3）val >= r.start - 1：val 紧邻 r 左侧（或覆盖），将 r.start 更新为 min(val, r.start)；
// 4）否则与左右区间均不相邻，新建单点区间 [val, val]。
//
// 【图示推演】
// 依次 addNum(1), addNum(3), addNum(7), addNum(2), addNum(6)：
//   add(1): 情况4 -> {[1,1]}
//   add(3): 情况4 -> {[1,1], [3,3]}
//   add(7): 情况4 -> {[1,1], [3,3], [7,7]}
//   add(2): l=[1,1], r=[3,3], 1+1==2 且 3-1==2 -> 情况1合并 -> {[1,3], [7,7]}
//   add(6): l=[1,3], r=[7,7], 6 == 7-1 -> 情况3向左扩展 r -> {[1,3], [6,7]}
//
// 【复杂度分析】
// 时间复杂度：addNum() 为 O(log n)，getIntervals() 为 O(n)，其中 n 为当前区间个数。
// 空间复杂度：O(n)，有序映射存储所有不相交区间。
// ============================================================================
// clang-format on

class SummaryRanges {
    private TreeMap<Integer, int[]> mp;

    public SummaryRanges() {
        mp = new TreeMap<>();
    }

    public void addNum(int val) {
        // 借助 TreeMap 分别找左端点 <= val 的最大区间 l 和 >= val 的最小区间 r
        Integer l = mp.floorKey(val);
        Integer r = mp.ceilingKey(val);
        // val 恰好连接左右两个相邻区间，将 r 并入 l 并删去 r
        if (l != null && r != null && mp.get(l)[1] + 1 == val && mp.get(r)[0] - 1 == val) {
            mp.get(l)[1] = mp.get(r)[1];
            mp.remove(r);
        // val 被 l 包含或紧接 l 右侧，尝试向右延伸 l
        } else if (l != null && val <= mp.get(l)[1] + 1) {
            mp.get(l)[1] = Math.max(val, mp.get(l)[1]);
        // val 紧接 r 左侧，向左延伸 r（注：r 的左端点键仍大于 val 仅在此处特判）
        } else if (r != null && val >= mp.get(r)[0] - 1) {
            mp.get(r)[0] = Math.min(val, mp.get(r)[0]);
        } else {
            // 与左右区间均有间隔，插入新区间 [val, val]
            mp.put(val, new int[] {val, val});
        }
    }

    public int[][] getIntervals() {
        int[][] res = new int[mp.size()][2];
        int i = 0;
        for (int[] range : mp.values()) {
            res[i++] = range;
        }
        return res;
    }
}

/**
 * Your SummaryRanges object will be instantiated and called as such:
 * SummaryRanges obj = new SummaryRanges();
 * obj.addNum(val);
 * int[][] param_2 = obj.getIntervals();
 */