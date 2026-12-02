// clang-format off
// ============================================================================
// 716. 最大栈 - 方法一：双向链表 + 有序集合
//
// 【算法思路】
// 最大栈既需要像普通栈一样 O(1) 访问/弹出栈顶，又需要在 O(log n) 时间内查询当前最大值并在 popMax 时从栈中任意位置摘除「最靠近栈顶的」最大值。
// 因此将两套结构协同绑定：
// 1) 双向链表 stk 按入栈时间顺序串联所有节点，支持在 O(1) 时间内尾插、尾删及根据节点引用直接从中间摘除任意节点；
// 2) 有序映射/集合按节点数值从小到大索引这些链表节点（当存在多个相同最大值时，按入栈先后保存或定位到最晚入栈的节点），支持 O(log n) 插入、删除与提取最大值。
// 任何弹出操作（pop 或 popMax）均同步从双向链表与有序集合中删除同一节点，保持两者严格一致。
//
// 【图示推演】
// 示例：push(5) -> push(1) -> push(5) -> top() -> popMax() -> top() -> peekMax() -> pop()
//   push(5, 1, 5): 链表 [5(A) <-> 1 <-> 5(B)]；有序集合 {1: [1], 5: [5(A), 5(B)]}
//   top()    -> 链表尾 5(B) -> 返回 5
//   popMax() -> 取有序集合最大键 5 的最晚节点 5(B)，从链表与集合同步摘除 -> 返回 5
//   此时链表 [5(A) <-> 1]，top() 返回 1，peekMax() 返回 5
//   pop()    -> 弹出链表尾 1，同时从集合移除 1 -> 返回 1
//
// 【复杂度分析】
// - 时间复杂度：top 为 O(1)；push、pop、peekMax（若 O(1) 取尾元素则 peekMax 为 O(1) 或 O(log n)）、popMax 均为 O(log n)。
// - 空间复杂度：O(n)，双向链表与有序集合各存 n 个节点引用。
//
// 【语言实现说明】
// C++ 实现采用 std::list 双向链表与 std::multimap<int, list<int>::iterator>。由于 multimap 插入同键元素会落在等值区间末尾，pop() 用 --tm.upper_bound(ans) 删除最晚入栈的对应值，popMax() 用 --tm.end() 摘除最靠近栈顶的最大值。
// ============================================================================
// clang-format on

class MaxStack {
public:
    MaxStack() {
    }

    void push(int x) {
        // 在双向链表尾部追加元素，并将链表迭代器存入 multimap 索引
        stk.push_back(x);
        tm.insert({x, --stk.end()});
    }

    int pop() {
        auto it = --stk.end();
        int ans = *it;
        // 定位等价键区间的最后一个元素（即栈顶最近入栈的同值节点）并同步删除
        auto mit = --tm.upper_bound(ans);
        tm.erase(mit);
        stk.erase(it);
        return ans;
    }

    int top() {
        return stk.back();
    }

    int peekMax() {
        // multimap 尾部键值对的 key 即当前栈内最大值
        return tm.rbegin()->first;
    }

    int popMax() {
        // 取有序表最末元素（最大值中最靠近栈顶者），同步从 multimap 与 list 摘除
        auto mit = --tm.end();
        auto it = mit->second;
        int ans = *it;
        tm.erase(mit);
        stk.erase(it);
        return ans;
    }

private:
    multimap<int, list<int>::iterator> tm;
    list<int> stk;
};

/**
 * Your MaxStack object will be instantiated and called as such:
 * MaxStack* obj = new MaxStack();
 * obj->push(x);
 * int param_2 = obj->pop();
 * int param_3 = obj->top();
 * int param_4 = obj->peekMax();
 * int param_5 = obj->popMax();
 */