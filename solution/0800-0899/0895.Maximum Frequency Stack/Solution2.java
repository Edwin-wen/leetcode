// clang-format off
// ============================================================================
// 895. 最大频率栈 - 方法二：双哈希表（按频率分层栈）
//
// 【算法思路】
// 维护哈希表 cnt 记录每个元素当前频率，维护哈希表 d 将每个频率 f 映射到一个仅存放「当时压入时频率恰好为 f」的元素栈，并用 mx 记录当前最大频率。
// push(val) 时将 cnt[val] 加 1 记为 t，把 val 压入栈 d[t]，并用 t 更新最大频率 mx。
// pop() 时直接从最高频率栈 d[mx] 弹出栈顶元素 val（天然是最接近栈顶的最高频元素），将 cnt[val] 减 1；若 d[mx] 变空，则将 mx 减 1。
//
// 【图示推演】
// 依次 push: 5, 7, 5, 7, 4, 5 后各频率桶状态：
// d[1] = [5, 7, 4]
// d[2] = [5, 7]
// d[3] = [5]       <-- mx = 3
// pop() -> 从 d[3] 弹出 5，d[3] 空故 mx 降为 2
// pop() -> 从 d[2] 弹出栈顶 7，d[2] 仍剩 [5]，mx 保持 2
//
// 【复杂度分析】
// 时间复杂度：push 与 pop 均为均摊 O(1)；空间复杂度 O(n)，其中 n 为压栈次数。
// ============================================================================
// clang-format on

class FreqStack {
    private Map<Integer, Integer> cnt = new HashMap<>();
    private Map<Integer, Deque<Integer>> d = new HashMap<>();
    private int mx;

    public FreqStack() {
    }

    public void push(int val) {
        // 更新元素频率 t 并压入频率桶 d[t] 的栈顶，刷新最大频率 mx
        cnt.put(val, cnt.getOrDefault(val, 0) + 1);
        int t = cnt.get(val);
        d.computeIfAbsent(t, k -> new ArrayDeque<>()).push(val);
        mx = Math.max(mx, t);
    }

    public int pop() {
        // 弹出最高频率桶 d[mx] 的栈顶元素，并同步减少其频率
        int val = d.get(mx).pop();
        cnt.put(val, cnt.get(val) - 1);
        // 当最高频率桶为空时将 mx 下调 1
        if (d.get(mx).isEmpty()) {
            --mx;
        }
        return val;
    }
}

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack obj = new FreqStack();
 * obj.push(val);
 * int param_2 = obj.pop();
 */