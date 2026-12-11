import React, { useState, useEffect } from 'react';
import { useParams, useNavigate } from 'react-router-dom';
import axiosClient from '../api/axiosClient';
import { useAuth } from '../context/AuthContext';

export default function BikeDetails() {
  const { id } = useParams();
  const [bike, setBike] = useState(null);
  const navigate = useNavigate();
  const { user } = useAuth();

  useEffect(() => {
    axiosClient.get(`/bikes/${id}`).then((res) => setBike(res.data));
  }, [id]);

  const handleOrder = async () => {
    if (!user) {
      alert('Please login to order');
      navigate('/login');
      return;
    }
    try {
      await axiosClient.post('/orders', { bikeId: bike.bikeId, paymentMode: 'CASH' });
      alert('Order placed!');
    } catch (err) {
      alert('Order failed');
    }
  };

  if (!bike) return <div>Loading...</div>;

  return (
    <div style={{ padding: 20 }}>
      <h2>{bike.brand} {bike.modelName}</h2>
      <p>Engine: {bike.engineCapacity}cc</p>
      <p>Price: ₹{bike.price}</p>
      <p>On-road: ₹{bike.onRoadPrice}</p>
      <p>Colors: {bike.colorOptions}</p>
      <p>Stock: {bike.stockQuantity}</p>
      <button onClick={handleOrder}>Order Now</button>
    </div>
  );
}
