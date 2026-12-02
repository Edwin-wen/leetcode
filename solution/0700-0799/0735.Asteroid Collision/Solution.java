// clang-format off
// ============================================================================
// 735. 小行星碰撞 - 方法一：栈模拟
//
// 【算法思路】
// 只有「栈顶向右 (> 0) 且当前行星向左 (< 0)」时才会相撞；同向或背向而行永不相撞。
// 从左到右遍历小行星 x，用栈 stk 维护当前仍存活的行星序列：
// 1. 若 x > 0，它不会撞上左方任何行星，直接入栈。
// 2. 若 x < 0，循环弹出栈顶所有质量严格小于 -x 的右行行星；随后若栈顶质量恰好等于 -x 则双双爆炸（弹栈）；若栈空或栈顶也是左行 (< 0)，则 x 存活并入栈。
//
// 【图示推演】
// asteroids = [3, 5, -6, 2, -1, 4]
// x=3  -> stk=[3];     x=5  -> stk=[3, 5]
// x=-6 -> 5<6 弹 5, 3<6 弹 3, 栈空 -> -6 入栈: stk=[-6]
// x=2  -> stk=[-6, 2]; x=-1 -> 2>1 不炸, -1 湮灭: stk=[-6, 2]
// x=4  -> stk=[-6, 2, 4] -> 返回 [-6, 2, 4]
//
// 【复杂度分析】
// 时间复杂度 O(n)，空间复杂度 O(n)（栈空间），每个元素至多入栈出栈各一次。
// ============================================================================
// clang-format on

class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Deque<Integer> stk = new ArrayDeque<>();
        for (int x : asteroids) {
            if (x > 0) {
                stk.offerLast(x);
            } else {
                // 右行栈顶质量小于 |-x| 时爆炸出栈，继续向左碰撞
                while (!stk.isEmpty() && stk.peekLast() > 0 && stk.peekLast() < -x) {
                    stk.pollLast();
                }
                // 遇到等质量的右行栈顶时双方一起爆炸
                if (!stk.isEmpty() && stk.peekLast() == -x) {
                    stk.pollLast();
                // 没有可碰撞的右行行星时，将存活的左行行星 x 入栈
                } else if (stk.isEmpty() || stk.peekLast() < 0) {
                    stk.offerLast(x);
                }
            }
        }
        return stk.stream().mapToInt(Integer::valueOf).toArray();
    }
}