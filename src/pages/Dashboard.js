import React, { useState, useEffect } from 'react';
import { Grid, Card, CardContent, Typography, Box, Alert } from '@mui/material';
import { productAPI, orderAPI } from '../services/api';

const Dashboard = () => {
  const [stats, setStats] = useState({
    totalProducts: 0,
    lowStockProducts: 0,
    totalOrders: 0,
    pendingOrders: 0
  });
  const [lowStockItems, setLowStockItems] = useState([]);

  useEffect(() => {
    fetchDashboardData();
  }, []);

  const fetchDashboardData = async () => {
    try {
      const [products, lowStock, orders, pendingOrders] = await Promise.all([
        productAPI.getAll(),
        productAPI.getLowStock(),
        orderAPI.getAll(),
        orderAPI.getByStatus('PENDING')
      ]);

      setStats({
        totalProducts: products.data.length,
        lowStockProducts: lowStock.data.length,
        totalOrders: orders.data.length,
        pendingOrders: pendingOrders.data.length
      });

      setLowStockItems(lowStock.data);
    } catch (error) {
      console.error('Error fetching dashboard data:', error);
    }
  };

  return (
    <Box>
      <Typography variant="h4" gutterBottom>
        Dashboard
      </Typography>
      
      <Grid container spacing={3} sx={{ mb: 3 }}>
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Typography color="textSecondary" gutterBottom>
                Total Products
              </Typography>
              <Typography variant="h5">
                {stats.totalProducts}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Typography color="textSecondary" gutterBottom>
                Low Stock Items
              </Typography>
              <Typography variant="h5" color="error">
                {stats.lowStockProducts}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Typography color="textSecondary" gutterBottom>
                Total Orders
              </Typography>
              <Typography variant="h5">
                {stats.totalOrders}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
        <Grid item xs={12} sm={6} md={3}>
          <Card>
            <CardContent>
              <Typography color="textSecondary" gutterBottom>
                Pending Orders
              </Typography>
              <Typography variant="h5" color="warning.main">
                {stats.pendingOrders}
              </Typography>
            </CardContent>
          </Card>
        </Grid>
      </Grid>

      {lowStockItems.length > 0 && (
        <Alert severity="warning" sx={{ mb: 2 }}>
          <Typography variant="h6">Low Stock Alert</Typography>
          {lowStockItems.map(item => (
            <Typography key={item.id}>
              {item.name} - Stock: {item.stockQuantity}
            </Typography>
          ))}
        </Alert>
      )}
    </Box>
  );
};

export default Dashboard;