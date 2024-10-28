
<template>
  <div class="users">
    <div class="top">
      <div>
        <span>用户名称：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
      </div>

      <div>
        <span>账号：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
      </div>
      <div>
        <span>手机号码：</span>
        <a-input :style="{width:'200px'}" placeholder="请输入用户名称" button/>
      </div>
      <div>
        <a-button type="primary">搜索</a-button>
        <a-button>重置</a-button>
      </div>
    </div>

    <div class="wrapper">
      <a-table :data="data" :bordered="{cell:true}">
        <template #columns>
          <a-table-column title="姓名" data-index="name"></a-table-column>
          <a-table-column title="账号" data-index="username"></a-table-column>
          <a-table-column title="手机号" data-index="phone"></a-table-column>
          <a-table-column title="邮箱" data-index="email"></a-table-column>
          <a-table-column title="地址" data-index="address"></a-table-column>
          <a-table-column title="操作" data-index="optional" width="200">
            <template #cell="{record}" class="option">
              <a-button type="primary" @click="$modal.info({title:'Name',content:record.name })">修改</a-button>
              <a-button status="danger" @click="$modal.info({title:'删除'})">删除</a-button>
            </template>
          </a-table-column>
        </template>
      </a-table>
    </div>

  </div>

</template>


<script>
export default {
  data() {

    const data = [
        {
          key: '1',
          name: 'Jane Doe',
          username:'123456',
          phone:'0123456789',
          email:'jane.doe@example.com',
          address: '32 Park Road, London',
        }
    ];
    return {
      input:"",
      data
    };
  }
}
</script>

<style scoped>
.users{
  margin: 30px;
}
span {
  color: black;
}

.top {
  display: flex;
  align-items: center;
  button{
    margin-left: 30px;
  }
}

.top > div {
  margin-left: 40px;
}

.wrapper{
  margin-top: 50px;
  button{
    margin-left: 15px;
  }
}

</style>