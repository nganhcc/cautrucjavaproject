-- SQL Server Database Setup Script for DAKH Project
-- Run this script in SQL Server Management Studio or sqlcmd

-- Create database if it doesn't exist
IF NOT EXISTS (SELECT * FROM sys.databases WHERE name = 'DLKH')
BEGIN
    CREATE DATABASE DLKH;
    PRINT 'Database DLKH created successfully.';
END
ELSE
BEGIN
    PRINT 'Database DLKH already exists.';
END

-- Use the database
USE DLKH;

-- Create table if it doesn't exist
IF NOT EXISTS (SELECT * FROM sys.objects WHERE object_id = OBJECT_ID(N'[dbo].[tbKhachhang]') AND type in (N'U'))
BEGIN
    CREATE TABLE tbKhachhang (
        SoTK VARCHAR(50) PRIMARY KEY,
        Hoten VARCHAR(100) NOT NULL,
        GT VARCHAR(10) NOT NULL,
        Diachi VARCHAR(100) NOT NULL,
        Sodu DECIMAL(10,2) NOT NULL DEFAULT 0
    );
    PRINT 'Table tbKhachhang created successfully.';
END
ELSE
BEGIN
    PRINT 'Table tbKhachhang already exists.';
END

-- Insert some sample data
IF NOT EXISTS (SELECT * FROM tbKhachhang WHERE SoTK = '001')
BEGIN
    INSERT INTO tbKhachhang (SoTK, Hoten, GT, Diachi, Sodu) VALUES 
    ('001', 'Nguyen Van A', 'Nam', 'Ha Noi', 1000000.00),
    ('002', 'Tran Thi B', 'Nữ', 'TP Ho Chi Minh', 2000000.00),
    ('003', 'Le Van C', 'Nam', 'Hai Phong', 1500000.00);
    PRINT 'Sample data inserted successfully.';
END
ELSE
BEGIN
    PRINT 'Sample data already exists.';
END

-- Verify the setup
SELECT 'Setup completed successfully!' as Status;
SELECT COUNT(*) as TotalCustomers FROM tbKhachhang;
