# ============================================================================
# 919. 完全二叉树插入器 - 方法一：BFS
#
# 【算法思路】
# 1. 完全二叉树按层序编号（0-based）存入数组 tree 后，满足堆的父子下标关系：下标为 k 的节点其父节点下标为 (k - 1) // 2。
# 2. 构造时使用 BFS 层序遍历整棵树，将所有节点依次加入数组 tree。
# 3. insert(val) 时，新节点将位于下标 tree.size()，其父节点必为 p = tree[(tree.size() - 1) / 2]；将新节点追加到 tree 并挂载到 p 的左或右空位，返回 p.val。
#
# 【图示推演】
# 初始树 [1, 2] -> BFS 存入数组 tree = [1, 2]：
#   insert(3): len=2 -> 父下标 (2-1)//2 = 0 (节点 1)，1.right = 3 -> tree=[1,2,3]，返回 1
#   insert(4): len=3 -> 父下标 (3-1)//2 = 1 (节点 2)，2.left  = 4 -> tree=[1,2,3,4]，返回 2
#   get_root(): 返回 tree[0] (节点 1)。
#
# 【复杂度分析】
# - 时间复杂度：初始化 O(n)，insert 与 get_root 均为 O(1)。
# - 空间复杂度：O(n)，数组 tree 存储所有节点引用。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class CBTInserter:

    def __init__(self, root: Optional[TreeNode]):
        self.tree = []
        q = deque([root])
        while q:
            for _ in range(len(q)):
                node = q.popleft()
                # BFS 层序遍历将所有节点按完全二叉树顺序存入列表
                self.tree.append(node)
                if node.left:
                    q.append(node.left)
                if node.right:
                    q.append(node.right)

    def insert(self, val: int) -> int:
        # 利用完全二叉树性质 O(1) 定位新节点的父节点
        p = self.tree[(len(self.tree) - 1) // 2]
        node = TreeNode(val)
        self.tree.append(node)
        # 优先挂在父节点左空位，否则挂在右空位
        if p.left is None:
            p.left = node
        else:
            p.right = node
        return p.val

    def get_root(self) -> Optional[TreeNode]:
        return self.tree[0]


# Your CBTInserter object will be instantiated and called as such:
# obj = CBTInserter(root)
# param_1 = obj.insert(val)
# param_2 = obj.get_root()
