# ============================================================================
# 478. 在圆内随机生成点 - 方法一：极坐标平方根变换采样
#
# 【题目描述】
# 给定圆的半径和圆心的位置，实现函数 randPoint ，在圆中产生均匀随机点。
#
# 实现 Solution 类:
#
# - Solution(double radius, double x_center, double y_center) 用圆的半径 radius 和圆心的位置 (x_center, y_center) 初始化对象
#
# - randPoint() 返回圆内的一个随机点。圆周上的一点被认为在圆内。答案作为数组返回 [x, y] 。
#
# 示例 1：
#
# 输入:
# ["Solution","randPoint","randPoint","randPoint"]
# [[1.0, 0.0, 0.0], [], [], []]
# 输出: [null, [-0.02493, -0.38077], [0.82314, 0.38945], [0.36572, 0.17248]]
# 解释:
# Solution solution = new Solution(1.0, 0.0, 0.0);
# solution.randPoint ();//返回[-0.02493，-0.38077]
# solution.randPoint ();//返回[0.82314,0.38945]
# solution.randPoint ();//返回[0.36572,0.17248]
#
# 提示：
#
# - 0 < radius <= 10^8
#
# - -10^7 <= x_center, y_center <= 10^7
#
# - randPoint 最多被调用 3 * 10^4 次
#
# 【算法思路】
# 在圆盘内均匀随机采样点时，若直接按均匀分布选取极径 r in [0, R] 和极角 theta in [0, 2*pi)，则靠近圆心处的单位面积内落点密度会偏高。
# 由于圆环面积微元 dS = r dr d(theta) = (1/2) d(r^2) d(theta) 与 r^2 成正比，因此必须让「极径的平方 r^2」在 [0, R^2] 上均匀分布，即令实际极径 length = R * sqrt(U(0, 1)) = sqrt(U(0, R^2))。
# 极角在 [0, 2*pi) 上均匀随机生成，最后转为直角坐标 [cx + length * cos(angle), cy + length * sin(angle)]。
#
# 【图示推演】
# 设圆心 (0, 0), 半径 R = 1：
# 随机生成面积比例 u = U(0, 1) (例如 u = 0.25) 与角度 a = U(0, 2*pi) (例如 pi/3)
# 极径 length = sqrt(0.25) = 0.5（对应半径 0.5 以内面积恰占总圆面积 0.25）
# 直角坐标 x = 0 + 0.5 * cos(pi/3) = 0.25, y = 0 + 0.5 * sin(pi/3) = 0.433。
#
# 【复杂度分析】
# 时间复杂度：O(1)，单次构造与 randPoint 调用均为常数次数学运算。
# 空间复杂度：O(1)，仅存储圆心与半径三个浮点数。
# ============================================================================

class Solution:
    def __init__(self, radius: float, x_center: float, y_center: float):
        self.radius = radius
        self.x_center = x_center
        self.y_center = y_center

    def randPoint(self) -> list[float]:
        # 在 [0, R^2] 均匀采样后开平方得到极径，避免圆心附近点密度过高
        length = math.sqrt(random.uniform(0, self.radius**2))
        # 均匀生成 [0, 2*pi) 的极角并转换为圆心偏移后的二维坐标
        degree = random.uniform(0, 1) * 2 * math.pi
        x = self.x_center + length * math.cos(degree)
        y = self.y_center + length * math.sin(degree)
        return [x, y]
