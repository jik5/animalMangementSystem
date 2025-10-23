/*
 Navicat Premium Data Transfer

 Source Server         : mysql
 Source Server Type    : MySQL
 Source Server Version : 50717
 Source Host           : localhost:3306
 Source Schema         : animal

 Target Server Type    : MySQL
 Target Server Version : 50717
 File Encoding         : 65001

 Date: 25/03/2025 18:42:44
*/

SET NAMES utf8mb4;
SET FOREIGN_KEY_CHECKS = 0;

-- ----------------------------
-- Table structure for a_animal
-- ----------------------------
DROP TABLE IF EXISTS `a_animal`;
CREATE TABLE `a_animal`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '动物名称',
  `gender` int(255) DEFAULT NULL COMMENT '性别',
  `habitat` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '栖息地',
  `age` int(10) DEFAULT NULL COMMENT '年龄',
  `stadium_id` int(11) DEFAULT NULL COMMENT '场馆id',
  `health` int(10) DEFAULT NULL COMMENT '健康状态 0 健康 1异常',
  `standard_id` int(10) DEFAULT NULL COMMENT '饲养规范id',
  `pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '图片',
  `introduce` varchar(1000) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '介绍',
  `type_id` int(11) DEFAULT NULL COMMENT '动物类别id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_animal
-- ----------------------------
INSERT INTO `a_animal` VALUES (1, '长颈鹿', 1, '非洲', 2, 1, 0, 1, '/pics/animals/changjinglu.png', '长颈鹿（学名：Giraffa camelopardalis）：是一种生长在非洲的反刍偶蹄动物，拉丁文名字的意思是“长着豹纹的骆驼”。它们是世界上现存最高的陆生动物。站立时由头至脚可达6-8米，体重约700千克，刚出生的幼仔就有1.5米高；皮毛颜色花纹有斑点和网纹型，头的额部宽，吻部较尖，耳大竖立，头顶有1对骨质短角，角外包覆皮肤和茸毛；颈特别长（约2米），颈背有1行鬃毛；体较短；四肢高而强健，前肢略长于后肢，蹄阔大；尾短小，尾端为黑色簇毛。', 2);
INSERT INTO `a_animal` VALUES (2, '非洲狮', 0, '非洲', 1, 1, 0, 2, '/pics/animals/shizi.png', '雄狮拥有夸张的鬃毛，体型硕大，是最大的猫科动物之一。它们生活在草原、疏林、半沙漠地带，以有蹄类动物为食，领地意识强，常在旱季因食物短缺而忍饥挨饿。', 2);
INSERT INTO `a_animal` VALUES (3, '大象', 1, '非洲', 5, 1, 0, 1, '/pics/animals/daxiang.png', '体躯庞大，是陆地上最大的哺乳动物，喜群居，性情警惕而暴躁。它们生活在多种自然环境中，以草为食，消化系统效率不高，一天中有16个小时用来采集食物。', 2);
INSERT INTO `a_animal` VALUES (4, '鲨鱼', 1, '太平洋', 2, 2, 0, 3, '/pics/animals/shark.png', '鲨鱼是脊索动物门软骨鱼纲动物的统称类，共有8目34科472种 [5]。鲨鱼体坚硬、肌肉发达；体形根据种类不同大小不一，总体呈现两头尖中间宽的形状；口鼻部分因种类而不同，有尖形、也有大而圆形；尾巴垂直向上呈新月形 [6]；雌性鲨鱼体型比雄性鲨鱼大，雌雄异体 [7', 3);

-- ----------------------------
-- Table structure for a_attendance_record
-- ----------------------------
DROP TABLE IF EXISTS `a_attendance_record`;
CREATE TABLE `a_attendance_record`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `uid` int(11) DEFAULT NULL COMMENT '用户id',
  `time` datetime(0) DEFAULT NULL COMMENT '打卡时间',
  `status` int(10) DEFAULT NULL COMMENT '打卡状态 1正常 2异常',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_attendance_record
-- ----------------------------
INSERT INTO `a_attendance_record` VALUES (1, 1, '2025-03-23 17:53:39', 2);
INSERT INTO `a_attendance_record` VALUES (2, 1, '2025-03-22 08:49:23', 1);
INSERT INTO `a_attendance_record` VALUES (6, 1, '2025-03-24 18:39:10', 2);

-- ----------------------------
-- Table structure for a_feedback
-- ----------------------------
DROP TABLE IF EXISTS `a_feedback`;
CREATE TABLE `a_feedback`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `uid` int(11) DEFAULT NULL COMMENT '用户id',
  `content` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '反馈内容',
  `publish_time` datetime(0) DEFAULT NULL COMMENT '提交时间',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 4 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_feedback
-- ----------------------------
INSERT INTO `a_feedback` VALUES (1, 1, '体验感非常好，好多我没见过的动物', '2025-03-19 16:13:01');
INSERT INTO `a_feedback` VALUES (2, 1, '太好玩啦，第二次来很划算', '2025-03-19 16:15:08');
INSERT INTO `a_feedback` VALUES (3, 1, '嘿嘿嘿', '2025-03-19 16:55:16');

-- ----------------------------
-- Table structure for a_feedback_pics
-- ----------------------------
DROP TABLE IF EXISTS `a_feedback_pics`;
CREATE TABLE `a_feedback_pics`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '反馈图片',
  `fid` int(11) DEFAULT NULL COMMENT '反馈表id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_feedback_pics
-- ----------------------------
INSERT INTO `a_feedback_pics` VALUES (1, '/pics/feedback/f3e25aa3181940abb82aac6c2faa8c0f.png', 1);
INSERT INTO `a_feedback_pics` VALUES (2, '/pics/feedback/9dee40126ccd4f3daa3f36d783fc1508.jpg', 1);
INSERT INTO `a_feedback_pics` VALUES (3, '/pics/feedback/880e031759694c3c84695bbcd0c363e1.jpg', 1);
INSERT INTO `a_feedback_pics` VALUES (4, '/pics/feedback/85264b58dbab4e31b5538e2cf4661622.jpg', 2);
INSERT INTO `a_feedback_pics` VALUES (5, '/pics/feedback/3cc5021b3aaf444fb8376ed323972906.jpg', 2);
INSERT INTO `a_feedback_pics` VALUES (6, '/pics/feedback/3cba4644a1a2431ab1ee9feeadbb6f6a.jpg', 3);

-- ----------------------------
-- Table structure for a_feeding
-- ----------------------------
DROP TABLE IF EXISTS `a_feeding`;
CREATE TABLE `a_feeding`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '饲养表id 饲养员和动物的对应关系',
  `uid` int(11) DEFAULT NULL COMMENT '用户id',
  `aid` int(11) DEFAULT NULL COMMENT '动物id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 20 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_feeding
-- ----------------------------
INSERT INTO `a_feeding` VALUES (1, 1, 1);
INSERT INTO `a_feeding` VALUES (13, 1, 2);
INSERT INTO `a_feeding` VALUES (17, 1, 3);
INSERT INTO `a_feeding` VALUES (19, 1, 4);

-- ----------------------------
-- Table structure for a_health
-- ----------------------------
DROP TABLE IF EXISTS `a_health`;
CREATE TABLE `a_health`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '动物健康信息记录id',
  `aid` int(255) DEFAULT NULL COMMENT '动物id',
  `food_count` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '饮食状况',
  `activity` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '活动量',
  `mental_state` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '精神状态',
  `uid` int(255) DEFAULT NULL COMMENT '记录人id',
  `status` int(255) DEFAULT NULL COMMENT '整体健康状态 0 正常 1异常',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_health
-- ----------------------------
INSERT INTO `a_health` VALUES (1, 1, '饮食正常', '活动量达标', '精神状态正常', 1, 0);

-- ----------------------------
-- Table structure for a_order
-- ----------------------------
DROP TABLE IF EXISTS `a_order`;
CREATE TABLE `a_order`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `orderno` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci NOT NULL COMMENT '订单编号',
  `create_time` datetime(0) DEFAULT NULL COMMENT '订单创建时间',
  `status` int(10) DEFAULT NULL COMMENT '订单状态 0未完成 1已完成',
  `uid` int(11) DEFAULT NULL COMMENT '用户id',
  `sum` decimal(10, 2) DEFAULT NULL COMMENT '总金额',
  `type` int(10) DEFAULT NULL COMMENT '购买状态 0 普通购买 1快速购买',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_order
-- ----------------------------
INSERT INTO `a_order` VALUES (1, 'b97370cd21894958b4439c3c4b156ff5', '2025-03-21 10:32:15', 0, 1, 180.00, 0);
INSERT INTO `a_order` VALUES (2, '5d823150421d48b6aafa228fa234f9e0', '2025-03-21 10:35:44', 0, 1, 59.90, 0);
INSERT INTO `a_order` VALUES (3, '70ed87653cbf4de7916615e388102f2f', '2025-03-21 10:38:19', 0, 1, 119.80, 0);
INSERT INTO `a_order` VALUES (4, '1e06a71044e94e2a8d55466c3835d84c', '2025-03-21 11:05:02', 0, 1, 72.50, 1);
INSERT INTO `a_order` VALUES (5, 'f00a3c53d5bb4b8983460d521ed129c6', '2025-03-24 18:00:28', 0, 1, 100.00, 1);
INSERT INTO `a_order` VALUES (6, '958e87d3c9144d0ca6ee80f0c89d75ec', '2025-03-24 18:02:24', 0, 1, 179.70, 0);

-- ----------------------------
-- Table structure for a_order_items
-- ----------------------------
DROP TABLE IF EXISTS `a_order_items`;
CREATE TABLE `a_order_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `oid` int(10) DEFAULT NULL COMMENT '订单id',
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '场馆名称',
  `pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '场馆图片',
  `num` int(11) DEFAULT NULL COMMENT '商品数量',
  `price` decimal(10, 2) DEFAULT NULL COMMENT '单价',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 8 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_order_items
-- ----------------------------
INSERT INTO `a_order_items` VALUES (1, 1, '非洲动物馆', '/pics/animals/yesheng.png', 3, 59.90);
INSERT INTO `a_order_items` VALUES (2, 2, '奇特海洋馆', '/pics/animals/haiyang.png', 1, 59.90);
INSERT INTO `a_order_items` VALUES (3, 3, '奇特海洋馆', '/pics/animals/haiyang.png', 1, 59.90);
INSERT INTO `a_order_items` VALUES (4, 3, '非洲动物馆', '/pics/animals/yesheng.png', 1, 59.90);
INSERT INTO `a_order_items` VALUES (5, 4, '非洲动物馆', '/pics/animals/yesheng.png', 1, 59.90);
INSERT INTO `a_order_items` VALUES (6, 5, '非洲动物馆', '/pics/animals/yesheng.png', 1, 59.90);
INSERT INTO `a_order_items` VALUES (7, 6, '奇特海洋馆', '/pics/animals/haiyang.png', 3, 59.90);

-- ----------------------------
-- Table structure for a_stadium
-- ----------------------------
DROP TABLE IF EXISTS `a_stadium`;
CREATE TABLE `a_stadium`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '场馆名称',
  `pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '场馆图片',
  `title` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '副标题',
  `introduce` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '场馆介绍',
  `price` decimal(10, 2) DEFAULT NULL COMMENT '场馆价格',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 3 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_stadium
-- ----------------------------
INSERT INTO `a_stadium` VALUES (1, '非洲动物馆', '/pics/animals/yesheng.png', '感受不一样的热带动物', '非洲大陆上的动物普遍体型较大，力量强大。例如，非洲象是陆地上最大的陆生动物，雄性体重可达6-7吨，肩高3-4米‌\r\n，主要以植物为食，包括草、树叶、果实和树皮等。', 59.90);
INSERT INTO `a_stadium` VALUES (2, '奇特海洋馆', '/pics/animals/haiyang.png', '感受深水动物的魅力', '非洲大陆上的动物普遍体型较大，力量强大。例如，非洲象是陆地上最大的陆生动物，雄性体重可达6-7吨，肩高3-4米‌\r\n，主要以植物为食，包括草、树叶、果实和树皮等。', 59.90);

-- ----------------------------
-- Table structure for a_stadium_items
-- ----------------------------
DROP TABLE IF EXISTS `a_stadium_items`;
CREATE TABLE `a_stadium_items`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `stadium_id` int(11) DEFAULT NULL COMMENT '场馆id',
  `animal_id` int(11) DEFAULT NULL COMMENT '动物id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 6 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_stadium_items
-- ----------------------------
INSERT INTO `a_stadium_items` VALUES (1, 1, 1);
INSERT INTO `a_stadium_items` VALUES (2, 1, 2);
INSERT INTO `a_stadium_items` VALUES (3, 1, 3);
INSERT INTO `a_stadium_items` VALUES (4, 2, 4);

-- ----------------------------
-- Table structure for a_standard
-- ----------------------------
DROP TABLE IF EXISTS `a_standard`;
CREATE TABLE `a_standard`  (
  `id` int(11) NOT NULL AUTO_INCREMENT COMMENT '饲养规范表id',
  `food` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '饮食标准',
  `active_space` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '活动空间要求',
  `care` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '日常护理',
  `aid` int(11) DEFAULT NULL COMMENT '动物id',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 2 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_standard
-- ----------------------------
INSERT INTO `a_standard` VALUES (1, '树叶', '长颈鹿园区', '禽驱虫', 1);

-- ----------------------------
-- Table structure for a_type
-- ----------------------------
DROP TABLE IF EXISTS `a_type`;
CREATE TABLE `a_type`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `name` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '动物类别名称',
  `sort` int(255) DEFAULT NULL COMMENT '排序字段',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 7 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_type
-- ----------------------------
INSERT INTO `a_type` VALUES (1, '鸟类', 2);
INSERT INTO `a_type` VALUES (2, '哺乳动物', 1);
INSERT INTO `a_type` VALUES (3, '鱼类', 3);
INSERT INTO `a_type` VALUES (4, '爬行类', 4);
INSERT INTO `a_type` VALUES (5, '极地动物', 5);
INSERT INTO `a_type` VALUES (6, '昆虫', 6);

-- ----------------------------
-- Table structure for a_user
-- ----------------------------
DROP TABLE IF EXISTS `a_user`;
CREATE TABLE `a_user`  (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `username` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '用户名',
  `password` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '密码',
  `pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '头像',
  `role` int(10) DEFAULT NULL COMMENT '权限 1管理员 2饲养员 3普通用户',
  `work_time` int(10) DEFAULT NULL COMMENT '工作年限',
  `certificate_pic` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '证书图片',
  `email` varchar(255) CHARACTER SET utf8 COLLATE utf8_general_ci DEFAULT NULL COMMENT '邮箱账号',
  PRIMARY KEY (`id`) USING BTREE
) ENGINE = InnoDB AUTO_INCREMENT = 5 CHARACTER SET = utf8 COLLATE = utf8_general_ci ROW_FORMAT = Dynamic;

-- ----------------------------
-- Records of a_user
-- ----------------------------
INSERT INTO `a_user` VALUES (1, '大白', '123123', '/pics/user/avatar.jpg', 3, 1, '2.jpg', '991313901@qq.com');
INSERT INTO `a_user` VALUES (2, '梦琪', '123123', '/pics/user/avatar.jpg', 2, 1, '/pics/user/avatar.jpg', '991313901@qq.com');
INSERT INTO `a_user` VALUES (3, '国胜', '123123', '/pics/user/avatar.jpg', 1, 1, '4.jpg', '991313901@qq.com');
INSERT INTO `a_user` VALUES (4, '河马', '123123', '/pics/user/4b3adb25b5394a21aeee51165432f3fd.jpg', 3, 2, '/pics/user/8c30be0086f844d9ac2c2bfeb353cbc2.jpg', '991313901@qq.com');

SET FOREIGN_KEY_CHECKS = 1;
