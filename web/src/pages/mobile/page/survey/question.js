export const questions = [
    {
        id: 1,
        title: "你的性别是？",
        type: "radio",
        options: [
            {label: "男", value: "A"},
            {label: "女", value: "B"}
        ]
    },
    {
        id: 2,
        title: "你目前所在的年级是？",
        type: "radio",
        options: [
            {label: "小学", value: "A"},
            {label: "初中", value: "B"},
            {label: "高中", value: "C"}
        ]
    },
    {
        id: 3,
        title: "你最早是通过什么途径了解到‘校园霸凌’这个词的？",
        type: "checkbox",
        options: [
            {label: "学校的宣传教育（如主题班会等）", value: "A"},
            {label: "家长的讲述", value: "B"},
            {label: "同学之间的交流", value: "C"},
            {label: "电视、网络等媒体报道", value: "D"},
            {label: "其他", value: "E"}
        ]
    },
    {
        id: 4,
        title: "你觉得以下哪些行为属于校园霸凌的范畴呢？",
        type: "checkbox",
        options: [
            {label: "言语上的辱骂、嘲讽、起侮辱性外号", value: "A"},
            {label: "肢体上的推搡、殴打、踢打他人", value: "B"},
            {label: "故意孤立、排挤某个同学，不让其参与集体活动", value: "C"},
            {label: "以强欺弱，强迫他人做不愿意做的事", value: "D"},
            {label: "在网络平台上发布恶意诋毁、污蔑同学的言论", value: "E"},
            {label: "其他", value: "F"}
        ]
    },
    {
        id: 5,
        title: "在你看来，校园霸凌在你们学校是一种怎样的存在状况呢？",
        type: "radio",
        options: [
            {label: "比较常见，时有发生", value: "A"},
            {label: "偶尔会出现", value: "B"},
            {label: "很少发生，几乎没怎么见到过", value: "C"},
            {label: "根本不存在，没听说过", value: "D"}
        ]
    },
    {
        id: 6,
        title: "你是否有过亲身经历校园霸凌的情况（包括被霸凌或者目睹霸凌行为）？",
        type: "radio",
        options: [
            {label: "有，被霸凌过", value: "A"},
            {label: "有，目睹过霸凌行为", value: "B"},
            {label: "没有，都未曾经历过", value: "C"}
        ]
    },
    {
        id: 7,
        title: "如果被霸凌过（选择A选项），那霸凌行为主要以哪种形式呈现呢？",
        type: "checkbox",
        options: [
            {label: "言语方面，例如被骂很难听的话、遭受嘲讽", value: "A"},
            {label: "肢体方面，像被推搡、被拳打脚踢等", value: "B"},
            {label: "社交方面，被同学们故意孤立、不跟自己玩", value: "C"},
            {label: "网络方面，收到来自同学的恶意网络信息", value: "D"},
            {label: "其他", value: "E"}
        ]
    },
    {
        id: 8,
        title: "你经历过的霸凌事件大多发生在什么地方呢？",
        type: "checkbox",
        options: [
            {label: "教室里面", value: "A"},
            {label: "学校操场", value: "B"},
            {label: "校园走廊", value: "C"},
            {label: "厕所区域", value: "D"},
            {label: "校外（上下学路上等）", value: "E"},
            {label: "其他", value: "F"}
        ]
    },
    {
        id: 9,
        title: "实施霸凌行为的人通常是哪些人呢？",
        type: "checkbox",
        options: [
            {label: "同班同学", value: "A"},
            {label: "同年级其他班同学", value: "B"},
            {label: "高年级同学", value: "C"},
            {label: "校外人员", value: "D"},
            {label: "不清楚", value: "E"}
        ]
    },
    {
        id: 10,
        title: "经历过霸凌（被霸凌或目睹）之后，你感觉自己的自信心有没有受到影响呢？",
        type: "radio",
        options: [
            {label: "受到极大影响，做什么都没信心了", value: "A"},
            {label: "受到一定影响，部分事情不敢尝试了", value: "B"},
            {label: "基本没受到影响", value: "C"}
        ]
    },
    {
        id: 11,
        title: "学习方面，你的专注力和成绩是否因霸凌而有所变化呢？",
        type: "radio",
        options: [
            {label: "专注力大幅下降，成绩下滑明显", value: "A"},
            {label: "专注力稍有下降，成绩有一点波动", value: "B"},
            {label: "基本没变化", value: "C"}
        ]
    },
    {
        id: 12,
        title: "在人际交往上，你现在是否变得更不愿意主动与他人交往了呢？",
        type: "radio",
        options: [
            {label: "是的，很不愿意主动和别人交流了", value: "A"},
            {label: "有点不愿意，只和熟悉的人交流多些", value: "B"},
            {label: "没有变化", value: "C"}
        ]
    },
    {
        id: 13,
        title: "当你第一次遇到霸凌情况（不管是被霸凌还是目睹）时，你当时采取了什么行动呢？",
        type: "checkbox",
        options: [
            {label: "直接反抗，跟对方理论或者还手", value: "A"},
            {label: "默默忍受，不敢吭声", value: "B"},
            {label: "赶紧跑开，远离霸凌者", value: "C"},
            {label: "告诉老师", value: "D"},
            {label: "告诉家长", value: "E"},
            {label: "找其他同学帮忙", value: "F"},
            {label: "其他", value: "G"}
        ]
    },
    {
        id: 14,
        title: "后续再遇到霸凌情况，你更倾向于选择哪种应对方式呢？",
        type: "radio",
        options: [
            {label: "自己想办法解决（如躲避等）", value: "A"},
            {label: "向老师求助", value: "B"},
            {label: "向家长求助", value: "C"},
            {label: "找好朋友一起应对", value: "D"},
            {label: "其他", value: "E"}
        ]
    },
    {
        id: 15,
        title: "你觉得向老师求助后，老师处理霸凌问题的效果如何呢？",
        type: "radio",
        options: [
            {label: "处理得很好，问题很快得到解决", value: "A"},
            {label: "处理得还可以，能缓解一下情况", value: "B"},
            {label: "处理效果不太好，没什么实质性作用", value: "C"},
            {label: "处理得很差，根本没解决问题", value: "D"}
        ]
    },
    {
        id: 16,
        title: "向家长求助后，家长的态度和做法让你满意吗？",
        type: "radio",
        options: [
            {label: "非常满意，家长很重视，积极帮忙解决问题", value: "A"},
            {label: "比较满意，家长有一定行动，但效果一般", value: "B"},
            {label: "不太满意，家长没太当回事", value: "C"},
            {label: "很不满意，家长还怪我自己", value: "D"}
        ]
    },
    {
        id: 17,
        title: "学校有没有开展过关于预防校园霸凌的活动呢？",
        type: "radio",
        options: [
            {label: "经常开展，觉得挺有用的", value: "A"},
            {label: "偶尔开展，有一点印象但效果一般", value: "B"},
            {label: "从来没开展过", value: "C"}
        ]
    },
    {
        id: 18,
        title: "如果你看到其他同学被霸凌，你会怎么做呢？",
        type: "radio",
        options: [
            {label: "主动制止，然后告诉老师", value: "A"},
            {label: "想帮忙但有点害怕，犹豫观望", value: "B"},
            {label: "当作没看见，不想惹麻烦", value: "C"}
        ]
    },
    {
        id: 19,
        title: "你认为学校还可以通过哪些方式来更好地预防校园霸凌呢？",
        type: "checkbox",
        options: [
            {label: "加强校园安保巡逻，及时发现并制止霸凌行为", value: "A"},
            {label: "多开展反霸凌主题的教育活动，提高同学们的意识", value: "B"},
            {label: "设立专门的校园霸凌投诉信箱或热线，方便举报", value: "C"},
            {label: "对霸凌者进行严肃的教育和处罚，起到威慑作用", value: "D"},
            {label: "其他", value: "E"}
        ]
    },
    {
        id: 20,
        title: "对于受霸凌同学缓解心理创伤，你觉得哪种方式比较有效呢？",
        type: "checkbox",
        options: [
            {label: "得到霸凌者真诚的道歉", value: "A"},
            {label: "老师和家长持续的关心和开导", value: "B"},
            {label: "参加专业的心理辅导课程或咨询", value: "C"},
            {label: "和好朋友倾诉，互相鼓励", value: "D"},
            {label: "其他", value: "E"}
        ]
    }
]