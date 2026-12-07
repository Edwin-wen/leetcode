// ============================================================================
// 2502. 设计内存分配器 - 方法一：数组直接模拟
// 【题目描述】
// 给你一个整数 n ，表示下标从 0 开始的内存数组的大小。所有内存单元开始都是空闲的。
//
// 请你设计一个具备以下功能的内存分配器：
//
// - 分配 一块大小为 size 的连续空闲内存单元并赋 id mID 。
//
// - 释放 给定 id mID 对应的所有内存单元。
//
// 注意：
//
// - 多个块可以被分配到同一个 mID 。
//
// - 你必须释放 mID 对应的所有内存单元，即便这些内存单元被分配在不同的块中。
//
// 实现 Allocator 类：
//
// - Allocator(int n) 使用一个大小为 n 的内存数组初始化 Allocator 对象。
//
// - int allocate(int size, int mID) 找出大小为 size 个连续空闲内存单元且位于 最左侧 的块，分配并赋 id mID 。返回块的第一个下标。如果不存在这样的块，返回 -1 。
//
// - int freeMemory(int mID) 释放 id mID 对应的所有内存单元。返回释放的内存单元数目。
//
// 示例：
//
// 输入
// ["Allocator", "allocate", "allocate", "allocate", "freeMemory", "allocate", "allocate", "allocate", "freeMemory", "allocate", "freeMemory"]
// [[10], [1, 1], [1, 2], [1, 3], [2], [3, 4], [1, 1], [1, 1], [1], [10, 2], [7]]
// 输出
// [null, 0, 1, 2, 1, 3, 1, 6, 3, -1, 0]
//
// 解释
// Allocator loc = new Allocator(10); // 初始化一个大小为 10 的内存数组，所有内存单元都是空闲的。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 0 。内存数组变为 [1, , , , , , , , , ]。返回 0 。
// loc.allocate(1, 2); // 最左侧的块的第一个下标是 1 。内存数组变为 [1,2, , , , , , , , ]。返回 1 。
// loc.allocate(1, 3); // 最左侧的块的第一个下标是 2 。内存数组变为 [1,2,3, , , , , , , ]。返回 2 。
// loc.freeMemory(2); // 释放 mID 为 2 的所有内存单元。内存数组变为 [1, ,3, , , , , , , ] 。返回 1 ，因为只有 1 个 mID 为 2 的内存单元。
// loc.allocate(3, 4); // 最左侧的块的第一个下标是 3 。内存数组变为 [1, ,3,4,4,4, , , , ]。返回 3 。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 1 。内存数组变为 [1,1,3,4,4,4, , , , ]。返回 1 。
// loc.allocate(1, 1); // 最左侧的块的第一个下标是 6 。内存数组变为 [1,1,3,4,4,4,1, , , ]。返回 6 。
// loc.freeMemory(1); // 释放 mID 为 1 的所有内存单元。内存数组变为 [ , ,3,4,4,4, , , , ] 。返回 3 ，因为有 3 个 mID 为 1 的内存单元。
// loc.allocate(10, 2); // 无法找出长度为 10 个连续空闲内存单元的空闲块，所有返回 -1 。
// loc.freeMemory(7); // 释放 mID 为 7 的所有内存单元。内存数组保持原状，因为不存在 mID 为 7 的内存单元。返回 0 。
//
// 提示：
//
// - 1 <= n, size, mID <= 1000
//
// - 最多调用 allocate 和 free 方法 1000 次
//
// 【算法思路】
// 使用长度为 n 的整型数组 m 模拟内存空间，0 表示空闲，正整数表示占用的 mID。
// allocate(size, mID)：从左到右扫描数组并累计连续空闲单元个数 cnt，遇到已占用单元则重置 cnt = 0；一旦 cnt == size，说明找到最左侧合法区间 [i - size + 1, i]，将其全部填充为 mID 并返回起始下标。
// freeMemory(mID)：遍历数组，将所有等于 mID 的位置清零并统计释放的单元总数。
// 【图示推演】
// n = 10, 初始 m = [0,0,0,0,0,0,0,0,0,0]
// allocate(1,1)->0, allocate(1,2)->1, allocate(1,3)->2 => m=[1,2,3,0,0,0,0,0,0,0]
// freeMemory(2)->1                                     => m=[1,0,3,0,0,0,0,0,0,0]
// allocate(3,4)->3 (最左连续3个0为[3..5])              => m=[1,0,3,4,4,4,0,0,0,0]
// 【复杂度分析】
// 时间复杂度：单次 allocate 与 freeMemory 均为 O(n)，q 次操作总时间复杂度 O(nq)。
// 空间复杂度：O(n)，内存数组占用 O(n) 空间。
// ============================================================================

class Allocator {
    private m: number[];

    constructor(n: number) {
        this.m = Array(n).fill(0);
    }

    allocate(size: number, mID: number): number {
        let cnt = 0;
        for (let i = 0; i < this.m.length; i++) {
            // 遇到已占用单元则重置连续空闲计数
            if (this.m[i] > 0) {
                cnt = 0;
            } else if (++cnt === size) {
                // 在最左侧连续空闲区间填入 mID 并返回首下标
                for (let j = i - size + 1; j <= i; j++) {
                    this.m[j] = mID;
                }
                return i - size + 1;
            }
        }
        return -1;
    }

    freeMemory(mID: number): number {
        let ans = 0;
        for (let i = 0; i < this.m.length; i++) {
            // 释放所有等于 mID 的单元并累加计数
            if (this.m[i] === mID) {
                this.m[i] = 0;
                ans++;
            }
        }
        return ans;
    }
}

/**
 * Your Allocator object will be instantiated and called as such:
 * var obj = new Allocator(n)
 * var param_1 = obj.allocate(size,mID)
 * var param_2 = obj.freeMemory(mID)
 */
