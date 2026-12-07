// ============================================================================
// 251. 展开二维向量 - 方法一：双指针惰性定位
//
// 【题目描述】
// 请设计并实现一个能够展开二维向量的迭代器。该迭代器需要支持 next 和 hasNext 两种操作。
//
// 实现 Vector2D 类：
//
// - Vector2D(int[][] vec) 使用二维向量 vec 初始化对象
//
// - next() 从二维向量返回下一个元素并将指针移动到下一个位置。你可以假设对 next 的所有调用都是合法的。
//
// - hasNext() 当向量中还有元素返回 true，否则返回 false。
//
// 示例 1：
//
// 输入：
// ["Vector2D", "next", "next", "next", "hasNext", "hasNext", "next", "hasNext"]
// [[[[1, 2], [3], [4]]], [], [], [], [], [], [], []]
// 输出：
// [null, 1, 2, 3, true, true, 4, false]
//
// 解释：
// Vector2D vector2D = new Vector2D([[1, 2], [3], [4]]);
// vector2D.next(); // return 1
// vector2D.next(); // return 2
// vector2D.next(); // return 3
// vector2D.hasNext(); // return True
// vector2D.hasNext(); // return True
// vector2D.next(); // return 4
// vector2D.hasNext(); // return False
//
// 提示：
//
// - 0 <= vec.length <= 200
//
// - 0 <= vec[i].length <= 500
//
// - -500 <= vec[i][j] <= 500
//
// - 最多调用 next 和 hasNext 10^5 次。
//
// 进阶：尝试在代码中仅使用 C++ 提供的迭代器 或 Java 提供的迭代器。
//
// 【算法思路】
// 不预先展开整个二维数组，而是维护行指针 i 与列指针 j（初始均为 0），直接迭代原二维数组。
// 编写辅助方法 forward()：当 i 未越界且当前列下标 j 已达到第 i 行的长度时（包括空行 vec[i].length == 0 的情况），将 i 下移一行并将 j 重置为 0，直到 (i, j) 停在有效元素或完全越界为止。
// 调用 next() 时先执行 forward() 定位到有效元素，返回 vec[i][j] 并递增 j；调用 hasNext() 时先执行 forward()，再判断 i 是否仍小于总行数。
//
// 【图示推演】
// 以 vec = [[1, 2], [], [3]] 为例，初始 i=0, j=0：
//   next():    forward() 停在 (0,0) -> 返回 1, j=1
//   next():    forward() 停在 (0,1) -> 返回 2, j=2
//   hasNext(): forward() 见 j=2>=len(row0) -> i=1,j=0；又见 row1 为空 j=0>=0 -> i=2,j=0；i<3 => true
//   next():    forward() 停在 (2,0) -> 返回 3, j=1
//   hasNext(): forward() 移至 i=3,j=0 -> i < 3 为 false
//
// 【复杂度分析】
// 时间复杂度：构造 O(1)；next() 与 hasNext() 均摊 O(1)（指针 i、j 全程单调前进，总跳跃步数不超过总行数加总元素数）。
// 空间复杂度：O(1)，不额外拷贝扁平化数组（不计输入引用本身）。
// ============================================================================

class Vector2D {
    i: number;
    j: number;
    vec: number[][];

    constructor(vec: number[][]) {
        this.i = 0;
        this.j = 0;
        this.vec = vec;
    }

    next(): number {
        // 先调用 forward 对齐有效元素，再取值并自增 j
        this.forward();
        return this.vec[this.i][this.j++];
    }

    hasNext(): boolean {
        // 推进指针后判断行号是否仍小于矩阵行数
        this.forward();
        return this.i < this.vec.length;
    }

    forward(): void {
        // 若 j 到达当前行末尾则换行并清零列下标
        while (this.i < this.vec.length && this.j >= this.vec[this.i].length) {
            ++this.i;
            this.j = 0;
        }
    }
}

/**
 * Your Vector2D object will be instantiated and called as such:
 * var obj = new Vector2D(vec)
 * var param_1 = obj.next()
 * var param_2 = obj.hasNext()
 */
