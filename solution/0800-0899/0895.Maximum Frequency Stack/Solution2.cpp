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
public:
    FreqStack() {
    }

    void push(int val) {
        // 递增 val 频率并压入对应频率栈，同时维护最大频率 mx
        ++cnt[val];
        d[cnt[val]].push(val);
        mx = max(mx, cnt[val]);
    }

    int pop() {
        // 从当前最高频率栈顶取出最近压入的元素并扣减频率
        int val = d[mx].top();
        --cnt[val];
        d[mx].pop();
        // 若最高频率桶已空，则最大频率 mx 减 1
        if (d[mx].empty()) --mx;
        return val;
    }

private:
    unordered_map<int, int> cnt;
    unordered_map<int, stack<int>> d;
    int mx = 0;
};

/**
 * Your FreqStack object will be instantiated and called as such:
 * FreqStack* obj = new FreqStack();
 * obj->push(val);
 * int param_2 = obj->pop();
 */