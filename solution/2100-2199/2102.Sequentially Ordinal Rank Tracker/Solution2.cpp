// clang-format off
// ============================================================================
// 2102. 序列顺序查询 - 方法二：对顶堆（双优先队列）
//
// 【算法思路】
// 1. 由于 get 查询的名次严格从 1 开始逐次递增 1，可用对顶堆将景点分为两部分：good 堆存前 k 好的景点（堆顶为其中最差者，即第 k 好），bad 堆存其余较差景点（堆顶为其中最好者）。
// 2. add(name, score) 时：先将新景点压入 good 堆，再将 good 堆顶（最差者）弹出转入 bad 堆，保持 good 堆大小不变且所有元素优于 bad 堆。
// 3. get() 时：将 bad 堆顶（剩余最好者）弹出压入 good 堆，此时 good 堆大小加 1，其堆顶恰好为当前第 i 好的景点。
//
// 【图示推演】
// 初始: good=[], bad=[]
// add(「bradford」,2): good->bad => good=[], bad=[(2,bradford)]
// add(「branford」,3): good->bad => good=[], bad=[(3,branford),(2,bradford)]
// get(): bad 顶 (3,branford) 移入 good => good 顶 「branford」
// add(「alps」,2): 先入 good 再把最差 (2,alps) 移入 bad
// get(): bad 顶 (2,alps) 移入 good => good 顶 「alps」
//
// 【复杂度分析】
// 时间复杂度：单次 add 与 get 均为 O(log n)，其中 n 为已添加景点数。
// 空间复杂度：O(n)，两个优先队列共存储 n 个景点。
// ============================================================================
// clang-format on

using pis = pair<int, string>;

class SORTracker {
public:
    SORTracker() {
    }

    void add(string name, int score) {
        // 新景点先入 good 堆，再将 good 中最差者挤入 bad 堆
        good.push({-score, name});
        bad.push(good.top());
        good.pop();
    }

    string get() {
        // get 时从 bad 堆取出当前最好景点并入 good 堆
        good.push(bad.top());
        bad.pop();
        return good.top().second;
    }

private:
    // good 为大根堆（存 (-score, name) 使最差者在顶），bad 为小根堆（使最好者在顶）
    priority_queue<pis, vector<pis>, less<pis>> good;
    priority_queue<pis, vector<pis>, greater<pis>> bad;
};

/**
 * Your SORTracker object will be instantiated and called as such:
 * SORTracker* obj = new SORTracker();
 * obj->add(name,score);
 * string param_2 = obj->get();
 */