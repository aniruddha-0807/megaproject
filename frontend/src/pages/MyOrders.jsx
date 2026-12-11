import React, { useState, useEffect } from 'react';
import axiosClient from '../api/axiosClient';
import { useAuth } from '../context/AuthContext';

export default function MyOrders() {
  const { user } = useAuth();
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    if (!user) return;
    axiosClient.get('/orders/my').then((res) => setOrders(res.data));
  }, [user]);

  if (!user) return <div>Please login to view orders</div>;

  return (
    <div style={{ padding: 20 }}>
      <h2>My Orders</h2>
      <ul>
        {orders.map((order) => (
          <li key={order.orderId}>
            {order.bikeModelName} — {order.paymentStatus} — {order.deliveryStatus}
          </li>
        ))}
      </ul>
    </div>
  );
}
