# ============================================================================
# 2196. 根据描述创建二叉树 - 方法一：哈希表
# 【算法思路】
# 二叉树中各节点值互不相同。用哈希表 nodes 建立「节点值 -> TreeNode」的映射，用集合 children 记录所有作为子节点出现过的节点值。
# 遍历 descriptions，按需创建父节点和子节点，根据 isLeft 将子节点挂载到父节点的左或右指针上，并将子节点值加入 children。最后遍历 nodes，唯一不在 children 集合中的节点即为根节点。
# 【图示推演】
# 以 descriptions = [[20,15,1],[20,17,0],[50,20,1],[50,80,0]] 为例：
# 建边后：50(左:20, 右:80)，20(左:15, 右:17)
# nodes 键集：{20, 15, 17, 50, 80}
# children 集合：{15, 17, 20, 80}
# 差集 nodes - children = {50} -> 返回节点 50
# 【复杂度分析】
# 时间复杂度：O(n)，其中 n 为 descriptions 长度，建树与找根各遍历一次。
# 空间复杂度：O(n)，用于哈希表 nodes 和集合 children。
# ============================================================================

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution:
    def createBinaryTree(self, descriptions: list[list[int]]) -> Optional[TreeNode]:
        nodes = defaultdict(TreeNode)
        children = set()
        for parent, child, isLeft in descriptions:
            # 按需创建父节点与子节点并存入映射表 nodes
            if parent not in nodes:
                nodes[parent] = TreeNode(parent)
            if child not in nodes:
                nodes[child] = TreeNode(child)
            children.add(child)
            if isLeft:
                # 根据 isLeft 连接左右子树，同时记录子节点集合
                nodes[parent].left = nodes[child]
            else:
                nodes[parent].right = nodes[child]
        # 全部节点键集与子节点集合的差集即为根节点
        root = (set(nodes.keys()) - children).pop()
        return nodes[root]
