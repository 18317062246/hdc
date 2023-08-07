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




-- 楼盘状态 1:激活,2:冻结
ALTER TABLE [dbo].[EST_Estate] ADD EstateStatus [int] NULL 

-- 楼盘归属部门
ALTER TABLE [dbo].[EST_Estate] ADD DepartmentName [nvarchar](200) NULL

-- 片区地图围栏坐标
ALTER TABLE [dbo].[GEO_BusinessZone] ADD MapPoints [nvarchar](MAX) NULL

-- 栋座增加禁止开盘
ALTER TABLE [dbo].[EST_Building] ADD NoPublic [bit] NULL DEFAULT(0)

-- 房间增加禁止开盘
ALTER TABLE [dbo].[EST_House] ADD NoPublic [bit] NULL DEFAULT(0)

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
