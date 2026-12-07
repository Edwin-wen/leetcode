// clang-format off
// ============================================================================
// 281. 锯齿迭代器 - 方法一：循环指针与下标数组
//
// 【题目描述】
// 给出两个整数向量 v1 和 v2，请你实现一个迭代器，交替返回它们的元素。
//
// 实现 ZigzagIterator 类：
//
// - ZigzagIterator(List<int> v1, List<int> v2) 用两个向量 v1 和 v2 初始化对象。
//
// - boolean hasNext() 如果迭代器还有元素返回 true，否则返回 false。
//
// - int next() 返回迭代器的当前元素并将迭代器移动到下一个元素。
//
// 示例 1:
//
// 输入：v1 = [1,2], v2 = [3,4,5,6]
// 输出：[1,3,2,4,5,6]
// 解释：通过重复调用 next 直到 hasNext 返回 false，那么 next 返回的元素的顺序应该是：[1,3,2,4,5,6]。
//
// 示例 2:
//
// 输入：v1 = [1], v2 = []
// 输出：[1]
//
// 示例 3:
//
// 输入：v1 = [], v2 = [1]
// 输出：[1]
//
// 拓展：假如给你 k 个向量呢？你的代码在这种情况下的扩展性又会如何呢?
//
// 拓展声明：
//
// “锯齿” 顺序对于 k > 2 的情况定义可能会有些歧义。所以，假如你觉得 “锯齿” 这个表述不妥，也可以认为这是一种 “循环”。例如：
//
// 输入：v1 = [1,2,3], v2 = [4,5,6,7], v3 = [8,9]
// 输出：[1,4,8,2,5,9,3,6,7]
//
// 【算法思路】
// 题目要求交替返回两个向量中的元素，并在其中一个向量耗尽后继续输出另一个向量的剩余元素。
// 维护向量列表 vectors、各向量的当前读取下标数组 indexes，以及当前轮到的向量编号 cur（共 size 个向量）。
// 调用 next() 时直接取出 vectors[cur][indexes[cur]]，将对应下标加 1，再按 cur = (cur + 1) % size 切换到下一向量；调用 hasNext() 时若当前向量已读完，则循环切换 cur 直到找到仍有剩余元素的向量或回到起点 start。
//
// 【图示推演】
// 示例：v1 = [1, 2], v2 = [3, 4, 5, 6], indexes = [0, 0], cur = 0
// hasNext() -> v1[0] 有效 -> next() 返回 1, indexes=[1, 0], cur=1
// hasNext() -> v2[0] 有效 -> next() 返回 3, indexes=[1, 1], cur=0
// hasNext() -> v1[1] 有效 -> next() 返回 2, indexes=[2, 1], cur=1
// hasNext() -> v2[1] 有效 -> next() 返回 4 -> ... -> v1 已满时自动跳过 v1 仅输出 5, 6
//
// 【复杂度分析】
// - 时间复杂度：初始化、next() 与 hasNext() 均为均摊 O(k)，本题 k = 2 即 O(1)。
// - 空间复杂度：O(k)，仅需存储 k 个向量引用与对应读取下标（若计入输入存储则为 O(1) 额外空间）。
// ============================================================================
// clang-format on

public class ZigzagIterator {
    private int cur;
    private int size;
    private List<Integer> indexes = new ArrayList<>();
    private List<List<Integer>> vectors = new ArrayList<>();

    public ZigzagIterator(List<Integer> v1, List<Integer> v2) {
        cur = 0;
        size = 2;
        indexes.add(0);
        indexes.add(0);
        vectors.add(v1);
        vectors.add(v2);
    }

    public int next() {
        // 读取当前向量 cur 的下一个元素并推进其读取下标
        List<Integer> vector = vectors.get(cur);
        int index = indexes.get(cur);
        int res = vector.get(index);
        indexes.set(cur, index + 1);
        // 通过取模轮转到下一向量
        cur = (cur + 1) % size;
        return res;
    }

    public boolean hasNext() {
        int start = cur;
        // 跳过已耗尽的向量，定位到下一个有效向量
        while (indexes.get(cur) == vectors.get(cur).size()) {
            cur = (cur + 1) % size;
            // 绕回起点说明所有向量都已没有剩余元素
            if (start == cur) {
                return false;
            }
        }
        return true;
    }
}

/**
 * Your ZigzagIterator object will be instantiated and called as such:
 * ZigzagIterator i = new ZigzagIterator(v1, v2);
 * while (i.hasNext()) v[f()] = i.next();
 */