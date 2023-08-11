10.28.21.158

sh_for_max
123456


USE [HDC_MAX]
GO

/****** Object:  Table [dbo].[ORM_EstateAddress]    Script Date: 2023/8/7 16:59:49 ******/
SET ANSI_NULLS ON
GO

SET QUOTED_IDENTIFIER ON
GO

CREATE TABLE [dbo].[ORM_EstateAddress](
    [ID] [int] IDENTITY(1,1) NOT NULL,
    [EstateID] [int] NOT NULL,
    [ParentEstateID] [int] NULL CONSTRAINT [DF_ORM_EstateAddress_ParentEstateID]  DEFAULT ((0)),
    [AddressID] [int] NOT NULL,
    [IsDelete] [bit] NULL DEFAULT ((0)),
    [CreateTime] [datetime] NULL DEFAULT (getdate()),
    [UpdateTime] [datetime] NULL DEFAULT (getdate()),
    CONSTRAINT [PK_ORM_EstateAddress] PRIMARY KEY CLUSTERED
(
[ID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO


    USE [HDC_MAX]
    GO

/****** Object:  Table [dbo].[EST_EstateAddress]    Script Date: 2023/8/7 17:00:57 ******/
    SET ANSI_NULLS ON
    GO

    SET QUOTED_IDENTIFIER ON
    GO

CREATE TABLE [dbo].[EST_EstateAddress](
    [AddressID] [int] IDENTITY(1,1) NOT NULL,
    [Address] [nvarchar](200) NULL,
    [IsDelete] [bit] NULL DEFAULT ((0)),
    [CreateTime] [datetime] NULL DEFAULT (getdate()),
    [UpdateTime] [datetime] NULL DEFAULT (getdate()),
    CONSTRAINT [PK_EST_EstateAddress] PRIMARY KEY CLUSTERED
(
[AddressID] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO




-- 楼盘状态 1:激活,2:冻结 页面没有
ALTER TABLE [dbo].[EST_Estate] ADD EstateStatus [int] NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘状态 1:激活,2:冻结 页面没有' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'EstateStatus'
    GO
-- 是否豪宅盘
ALTER TABLE [dbo].[EST_Estate] ADD IsLuxurious bit NULL DEFAULT 0
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'是否豪宅盘 1 是 0 不是' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'IsLuxurious'
    GO

-- 街道ID
ALTER TABLE [dbo].[EST_Estate] ADD StreetID int NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'街道ID' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'StreetID'
    GO

-- 片区归属部门
ALTER TABLE [dbo].[GEO_BusinessZone] ADD DepartmentName [nvarchar](200) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'归属部门' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessZone', @level2type=N'COLUMN',@level2name=N'DepartmentName'
    GO
-- 片区地图围栏坐标
ALTER TABLE [dbo].[GEO_BusinessZone] ADD MapPoints [nvarchar](MAX) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地图围栏坐标' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_BusinessZone', @level2type=N'COLUMN',@level2name=N'MapPoints'
    GO

ALTER TABLE  [dbo].[GEO_Street] ADD MapPoints [nvarchar](MAX) NULL
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'地图围栏坐标' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'GEO_Street', @level2type=N'COLUMN',@level2name=N'MapPoints'
    GO
-- 栋座增加禁止开盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublic [bit] NULL DEFAULT(0)
EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'增加禁止开盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Building', @level2type=N'COLUMN',@level2name=N'NoPublic'
GO
-- 房间增加禁止开盘
ALTER TABLE [dbo].[EST_House] ADD NoPublic [bit] NULL DEFAULT(0)
 EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'增加禁止开盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_House', @level2type=N'COLUMN',@level2name=N'NoPublic'
GO

-- 增加产权性质，一对多
CREATE TABLE [dbo].[EST_EstatePropertyRight](
    [EstateID] [int] NOT NULL,
    [PropertyRight] [int] NOT NULL,
     CONSTRAINT [PK_EST_EstatePropertyRight] PRIMARY KEY CLUSTERED
    (
    [EstateID] ASC,
[PropertyRight] ASC
)WITH (PAD_INDEX = OFF, STATISTICS_NORECOMPUTE = OFF, IGNORE_DUP_KEY = OFF, ALLOW_ROW_LOCKS = ON, ALLOW_PAGE_LOCKS = ON) ON [PRIMARY]
    ) ON [PRIMARY]

    GO

--修改街道信息
ALTER TABLE [dbo].[GEO_Street] ALTER COLUMN  [StreetCode] [nvarchar](20)  NULL

-- 房间增加禁止开售盘
ALTER TABLE [dbo].[EST_House] ADD NoPublicSale [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开售盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_House', @level2type=N'COLUMN',@level2name=N'NoPublicSale'
    GO
-- 房间增加禁止开租盘盘
ALTER TABLE [dbo].[EST_House] ADD NoPublicRent [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_House', @level2type=N'COLUMN',@level2name=N'NoPublicRent'
    GO
-- 栋座增加禁止开售盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublicSale [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Building', @level2type=N'COLUMN',@level2name=N'NoPublicSale'
    GO

-- 栋座增加禁止开租盘盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublicRent [bit] NULL DEFAULT(0)
    EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'禁止开租盘盘' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Building', @level2type=N'COLUMN',@level2name=N'NoPublicRent'
    GO


EXEC sys.sp_addextendedproperty @name=N'MS_Description', @value=N'楼盘类别  一手：2 二手：3' , @level0type=N'SCHEMA',@level0name=N'dbo', @level1type=N'TABLE',@level1name=N'EST_Estate', @level2type=N'COLUMN',@level2name=N'MarketLevel'
    GO