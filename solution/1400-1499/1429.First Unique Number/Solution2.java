// clang-format off
// ============================================================================
// 1429. 第一个唯一数字 - 方法二：哈希表 + 队列懒删除
// 【算法思路】
// 使用哈希表 cnt 统计每个数字的出现频次，使用普通队列 q 按插入顺序保存所有出现过的数字。
// 调用 add(value) 时，直接将 cnt[value] 加 1 并将 value 追加到队尾，不做立即删除。
// 调用 showFirstUnique() 时执行懒删除：循环检查队首元素，只要其频次 cnt[front] != 1 就从队首弹出，直到队空或队首恰为唯一数字，最后返回队首元素（队空则返回 -1）。
// 【图示推演】
// 初始化 [2, 3, 5] -> cnt={2:1,3:1,5:1}, q=[2,3,5]
// add(5) -> cnt[5]=2, q=[2,3,5,5]; showFirstUnique() -> 队首 2 频次为 1 -> 返回 2
// add(2) -> cnt[2]=2, q=[2,3,5,5,2]; showFirstUnique() -> 弹出 2 -> 队首 3 频次为 1 -> 返回 3
// 【复杂度分析】
// 时间复杂度：初始化 O(n)，add 为 O(1)，showFirstUnique 均摊 O(1)（每个元素至多入队出队各一次）。
// 空间复杂度：O(n + q)，用于存储频次哈希表和队列。
// ============================================================================
// clang-format on

class FirstUnique {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Deque<Integer> q = new ArrayDeque<>();

    public FirstUnique(int[] nums) {
        for (int v : nums) {
            // 初始化统计频次并按序入队
            cnt.put(v, cnt.getOrDefault(v, 0) + 1);
            q.offer(v);
        }
    }

    public int showFirstUnique() {
        // 懒删除：循环弹出队首频次不为 1 的元素
        while (!q.isEmpty() && cnt.get(q.peekFirst()) != 1) {
            q.poll();
        }
        return q.isEmpty() ? -1 : q.peekFirst();
    }

    public void add(int value) {
        // 新增元素时递增频次并入队
        cnt.put(value, cnt.getOrDefault(value, 0) + 1);
        q.offer(value);
    }
}

/**
 * Your FirstUnique object will be instantiated and called as such:
 * FirstUnique obj = new FirstUnique(nums);
 * int param_1 = obj.showFirstUnique();
 * obj.add(value);
 */