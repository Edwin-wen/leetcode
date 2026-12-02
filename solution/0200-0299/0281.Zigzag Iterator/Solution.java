// clang-format off
// ============================================================================
// 281. 锯齿迭代器 - 方法一：循环指针与下标数组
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