// ============================================================================
// 1206. 设计跳表 - 方法一：多层索引链表（概率跳表）
// 【题目描述】
// 不使用任何库函数，设计一个 跳表 。
//
// 跳表 是在 O(log(n)) 时间内完成增加、删除、搜索操作的数据结构。跳表相比于树堆与红黑树，其功能与性能相当，并且跳表的代码长度相较下更短，其设计思想与链表相似。
//
// 例如，一个跳表包含 [30, 40, 50, 60, 70, 90] ，然后增加 80、45 到跳表中，以下图的方式操作：
//
// [图示见题面]
//
// 跳表中有很多层，每一层是一个短的链表。在第一层的作用下，增加、删除和搜索操作的时间复杂度不超过 O(n)。跳表的每一个操作的平均时间复杂度是 O(log(n))，空间复杂度是 O(n)。
//
// 了解更多 : https://oi-wiki.org/ds/skiplist/
//
// 在本题中，你的设计应该要包含这些函数：
//
// - bool search(int target) : 返回target是否存在于跳表中。
//
// - void add(int num): 插入一个元素到跳表。
//
// - bool erase(int num): 在跳表中删除一个值，如果 num 不存在，直接返回false. 如果存在多个 num ，删除其中任意一个即可。
//
// 注意，跳表中可能存在多个相同的值，你的代码需要处理这种情况。
//
// 示例 1:
//
// 输入
// ["Skiplist", "add", "add", "add", "search", "add", "search", "erase", "erase", "search"]
// [[], [1], [2], [3], [0], [4], [1], [0], [1], [1]]
// 输出
// [null, null, null, null, false, null, true, false, true, false]
//
// 解释
// Skiplist skiplist = new Skiplist();
// skiplist.add(1);
// skiplist.add(2);
// skiplist.add(3);
// skiplist.search(0); // 返回 false
// skiplist.add(4);
// skiplist.search(1); // 返回 true
// skiplist.erase(0); // 返回 false，0 不在跳表中
// skiplist.erase(1); // 返回 true
// skiplist.search(1); // 返回 false，1 已被擦除
//
// 提示:
//
// - 0 <= num, target <= 2 * 10^4
//
// - 调用search, add, erase操作次数不大于 5 * 10^4
//
// 【算法思路】
// 1. 维护带虚拟头节点 head 的多层有序链表，每层作为下层的稀疏索引；findClosest 在当前层向右滑动至最后一个严格小于 target 的前驱节点。
// 2. search/add/erase 均从最高层 level - 1 逐层向下定位前驱：add 以概率 p 随机生成新节点层高 lv 并逐层插入；erase 在每层断开首个值等于 num 的节点并在末尾收缩空高层。
// 【图示推演】
// L2: head ----------------> 50 --------> null
// L1: head -------> 30 ----> 50 ---> 70 -> null
// L0: head -> 10 -> 30 -> 40 -> 50 -> 70 -> null
// search(40): L2停head -> L1停30 -> L0停30，查 next=40 命中!
// 【复杂度分析】
// 时间复杂度：search/add/erase 期望均为 O(log n)；空间复杂度：期望 O(n)。
// ============================================================================

class Node {
    val: number;
    next: (Node | null)[];

    constructor(val: number, level: number) {
        this.val = val;
        this.next = Array(level).fill(null);
    }
}

class Skiplist {
    private static maxLevel: number = 32;
    private static p: number = 0.25;
    private head: Node;
    private level: number;

    constructor() {
        this.head = new Node(-1, Skiplist.maxLevel);
        this.level = 0;
    }

    search(target: number): boolean {
        let curr = this.head;
        for (let i = this.level - 1; i >= 0; i--) {
            // 在当前层找到严格小于 target 的最右前驱节点
            curr = this.findClosest(curr, i, target);
            if (curr.next[i] && curr.next[i]!.val === target) {
                return true;
            }
        }
        return false;
    }

    add(num: number): void {
        let curr = this.head;
        const level = this.randomLevel();
        const node = new Node(num, level);
        this.level = Math.max(this.level, level);

        for (let i = this.level - 1; i >= 0; i--) {
            curr = this.findClosest(curr, i, num);
            // 若当前层小于新节点随机层高，则在该层插入节点
            if (i < level) {
                node.next[i] = curr.next[i];
                curr.next[i] = node;
            }
        }
    }

    erase(num: number): boolean {
        let curr = this.head;
        let ok = false;

        for (let i = this.level - 1; i >= 0; i--) {
            curr = this.findClosest(curr, i, num);
            if (curr.next[i] && curr.next[i]!.val === num) {
                curr.next[i] = curr.next[i]!.next[i];
                ok = true;
            }
        }

        // 删除后移除顶部空层以保持跳表紧凑
        while (this.level > 1 && this.head.next[this.level - 1] === null) {
            this.level--;
        }

        return ok;
    }

    private findClosest(curr: Node, level: number, target: number): Node {
        while (curr.next[level] && curr.next[level]!.val < target) {
            curr = curr.next[level]!;
        }
        return curr;
    }

    private randomLevel(): number {
        let level = 1;
        while (level < Skiplist.maxLevel && Math.random() < Skiplist.p) {
            level++;
        }
        return level;
    }
}

/**
 * Your Skiplist object will be instantiated and called as such:
 * var obj = new Skiplist()
 * var param_1 = obj.search(target)
 * obj.add(num)
 * var param_3 = obj.erase(num)
 */
